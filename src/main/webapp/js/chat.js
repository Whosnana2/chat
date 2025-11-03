async function loadMessages() {
    const otherId = window.CHAT_OTHER_ID;
    const res = await fetch(`chat?with=${encodeURIComponent(otherId)}`, {
        method: "GET",
        headers: { "Accept": "application/json" }
    });

    if (!res.ok) return;

    const data = await res.json(); // [{id,from,to,text,time}, ...]
    const box = document.getElementById("messages");
    box.innerHTML = "";

    data.forEach(m => {
        const div = document.createElement("div");
        div.className = "msg " + (m.from === CURRENT_USER_ID ? "me" : "them");
        div.innerHTML = `
            <div class="bubble">
                <div class="text">${escapeHtml(m.text)}</div>
                <div class="time">${m.time}</div>
            </div>
        `;
        box.appendChild(div);
    });

    box.scrollTop = box.scrollHeight;
}

// Ми не знаємо CURRENT_USER_ID з сервера прямо тут.
// Маленький трюк: останнє повідомлення з class "me" буде визначатись після першого fetch.
// Або зробимо ще один endpoint типу /profile/me.json (варіант).
// Зараз давай зробимо простіше: я залишу це як TODO-коментар.
// Для демо можна тимчасово вважати, що якщо m.from !== otherId => "me".
let CURRENT_USER_ID = null;

function guessCurrentUserId(messages) {
    for (const m of messages) {
        if (m.from !== parseInt(window.CHAT_OTHER_ID)) {
            return m.from;
        }
    }
    return null;
}

// Перепишемо loadMessages щоб одразу визначати CURRENT_USER_ID
async function loadMessagesSmart() {
    const otherId = window.CHAT_OTHER_ID;
    const res = await fetch(`chat?with=${encodeURIComponent(otherId)}`, {
        method: "GET",
        headers: { "Accept": "application/json" }
    });

    if (!res.ok) return;

    const data = await res.json();
    if (CURRENT_USER_ID === null) {
        CURRENT_USER_ID = guessCurrentUserId(data);
    }

    const box = document.getElementById("messages");
    box.innerHTML = "";

    data.forEach(m => {
        const div = document.createElement("div");
        const cls = (m.from === CURRENT_USER_ID) ? "me" : "them";
        div.className = "msg " + cls;
        div.innerHTML = `
            <div class="bubble">
                <div class="text">${escapeHtml(m.text)}</div>
                <div class="time">${m.time}</div>
            </div>
        `;
        box.appendChild(div);
    });

    box.scrollTop = box.scrollHeight;
}

document.getElementById("sendForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const receiverId = document.getElementById("receiverId").value;
    const text = document.getElementById("messageText").value.trim();
    if (!text) return;

    await fetch("chat", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: `receiverId=${encodeURIComponent(receiverId)}&content=${encodeURIComponent(text)}`
    });

    document.getElementById("messageText").value = "";
    loadMessagesSmart();
});

// Оновлення кожні 2 секунди
setInterval(loadMessagesSmart, 2000);
loadMessagesSmart();

// Helpers
function escapeHtml(str) {
    return str
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;");
}
