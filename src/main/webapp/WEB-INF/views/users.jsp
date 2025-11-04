<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*, model.User" %>
<%
    Integer me = (Integer) session.getAttribute("userId");
    if (me == null) { response.sendRedirect("login"); return; }
    List<User> users = (List<User>) request.getAttribute("users");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Chats</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="sidebar">
    <div class="sidebar-header">
        <div>Telegram</div>
        <div>
            <a href="profile">Profile</a>
            <form method="post" action="logout" style="display:inline">
                <button class="logout-btn" type="submit">Logout</button>
            </form>
        </div>
    </div>
    <div class="chat-list">
        <% for(User u : users){ %>
        <a class="chat-item" href="chat?with=<%=u.getId()%>">
            <img class="avatar" src="<%=u.getAvatarUrl()%>" onerror="this.src='/avatars/default.png'">
            <div class="chat-item-info">
                <span class="name"><%= u.getFirstName() + " " + u.getLastName() %></span>
                <span class="status <%= u.isOnline() ? "online" : "" %>">
              <%= u.isOnline() ? "online" : "offline" %>
            </span>
            </div>
        </a>
        <% } %>
    </div>
</div>

<button class="theme-toggle" onclick="toggleTheme()">🌙 / ☀️</button>
<script src="../js/theme.js"></script>
</body>
</html>
