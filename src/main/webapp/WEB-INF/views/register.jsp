<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body class="auth-page">
<div class="auth-box">
    <h2>Sign up</h2>
    <form method="post" action="register">
        <input class="input" name="firstName" placeholder="First name" required>
        <input class="input" name="lastName" placeholder="Last name" required>
        <input class="input" name="login" placeholder="Username" required>
        <input class="input" type="email" name="email" placeholder="Email" required>
        <input class="input" type="password" name="password" placeholder="Password" required>
        <button class="btn">Register</button>
    </form>
    <p class="link-note">Already have an account? <a href="login">Sign in</a></p>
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
