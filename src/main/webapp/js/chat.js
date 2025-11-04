// === GLOBALS ===
let chatWith = null;
let myId = null;
let refreshTimer = null;

const msgBox = document.getElementById("messages");
const input = document.getElementById("msgInput");
const sendBtn = document.getElementById("sendBtn");
const emojiBtn = document.getElementById("emojiBtn");
const emojiPanel = document.getElementById("emojiPanel");


// === INIT ===
document.addEventListener("DOMContentLoaded", () => {
    myId = document.body.dataset.userid;
    chatWith = new URLSearchParams(window.location.search).get("with");

    if (!chatWith) {
        msgBox.innerHTML = "<p class='info'>Вибери користувача 👈</p>";
        return;
    }

    loadMessages();
    refreshTimer = setInterval(loadMessages, 2000);
});


// === LOAD MESSAGES ===
async function loadMessages() {
    try {
        let res = await fetch(`/chat?with=${chatWith}`);
        let data = await res.json();

        msgBox.innerHTML = "";

        data.forEach(m => {
            const div = document.createElement("div");
            div.className = `msg ${m.senderId == myId ? "out" : "in"}`;

            // Text
            if (m.content) {
                const text = document.createElement("div");
                text.className = "msg-text";
                text.textContent = m.content;
                div.appendChild(text);
            }

            // Media
            if (m.mediaUrl) {
                if (m.mediaType === "image") {
                    const img = document.createElement("img");
                    img.src = m.mediaUrl;
                    img.className = "chat-img";
                    div.appendChild(img);
                }
            }

            msgBox.appendChild(div);
        });

        msgBox.scrollTop = msgBox.scrollHeight;
    } catch (e) {
        console.log("load error", e);
    }
}


// === SEND MESSAGE ===
async function send() {
    const text = input.value.trim();
    if (!text) return;

    input.value = "";

    await fetch("/chat", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            receiverId: chatWith,
            content: text
        })
    });

    loadMessages();
}


// === EVENTS ===
sendBtn.onclick = send;

input.addEventListener("keydown", e => {
    if (e.key === "Enter" && !e.shiftKey) {
        e.preventDefault();
        send();
    }
});

emojiBtn.onclick = () => {
    emojiPanel.classList.toggle("show");
};


// === EMOJI PICKER ===
const emojis = ["😀","😁","😂","🤣","😊","😍","😘","😎","😡","😭","👍","👎","🔥","💯","❤️"];
emojiPanel.innerHTML = emojis.map(e => `<span class="em">${e}</span>`).join("");

emojiPanel.addEventListener("click", e => {
    if (e.target.classList.contains("em")) {
        input.value += e.target.textContent;
        emojiPanel.classList.remove("show");
        input.focus();
    }
});
