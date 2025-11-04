<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body class="auth-page">
<div class="auth-box">
    <h2>Sign in</h2>
    <form method="post" action="login">
        <input class="input" name="login" placeholder="Username" required>
        <input class="input" type="password" name="password" placeholder="Password" required>
        <button class="btn">Login</button>
    </form>
    <p class="link-note">Don't have an account? <a href="register">Sign up</a></p>
    <%
        String error = (String) request.getAttribute("error");
        if (error != null) { %>
    <div class="error-box"><%= error %></div>
    <% } %>
</div>

<button class="theme-toggle" onclick="toggleTheme()">🌙 / ☀️</button>
<script src="../js/theme.js"></script>
</body>
</html>
