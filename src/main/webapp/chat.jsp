<%
String otherId = request.getParameter("with");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Chat</title>
    <link rel="stylesheet" href="css/style.css"/>
</head>
<body>
<div class="topbar">
    <a href="users">Users</a>
    <a href="profile">Profile</a>
    <a href="logout">Logout</a>
</div>

<div class="chat-wrapper">
    <div id="messages" class="messages-box"></div>

    <form id="sendForm">
        <input type="hidden" id="receiverId" value="<%=otherId%>" />
        <input type="text" id="messageText" placeholder="Type message..." required />
        <button type="submit">Send</button>
    </form>
</div>

<script src="js/chat.js"></script>
<script>
    window.CHAT_OTHER_ID = "<%=otherId%>";
</script>
</body>
</html>
