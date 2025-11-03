<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Login</title>
    <link rel="stylesheet" href="css/style.css"/>
</head>
<body>
<div class="card">
    <h2>Login</h2>
    <form method="post" action="login">
        <label>Login or Email</label>
        <input name="loginOrEmail" required />

        <label>Password</label>
        <input type="password" name="password" required />

        <button type="submit">Sign in</button>
    </form>

    <p>Or <a href="register">Register</a></p>

    <p class="error"><%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %></p>
</div>
</body>
</html>
