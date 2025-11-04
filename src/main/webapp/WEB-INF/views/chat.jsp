<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Integer userId = (Integer) session.getAttribute("userId");
    if (userId == null) {
        response.sendRedirect("/login");
        return;
    }
%>
<!DOCTYPE html>
<html lang="uk" data-theme="light">
<head>
    <meta charset="UTF-8">
    <title>Чат</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body data-userid="<%=userId%>" class="chat-page">

<div class="sidebar">
    <a href="/users">👈 Назад</a>
    <button id="themeToggle" class="theme-switch">🌙/☀️</button>
</div>

<div class="chat-container">

    <div id="messages" class="messages"></div>

    <div class="chat-input-area">

        <button id="emojiBtn" class="emoji-btn">😊</button>

        <textarea id="msgInput" class="chat-input" placeholder="Напиши повідомлення..."></textarea>

        <button id="sendBtn" class="send-btn">➤</button>
    </div>

    <div id="emojiPanel" class="emoji-panel"></div>
</div>

<script src="/js/chat.js"></script>
<script src="/js/theme.js"></script>

</body>
</html>
