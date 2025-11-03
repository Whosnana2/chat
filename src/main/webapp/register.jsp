<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Register</title>
    <link rel="stylesheet" href="css/style.css"/>
</head>
<body>
<div class="card">
    <h2>Create account</h2>
    <form method="post" action="register">
        <label>First name</label>
        <input name="firstName" required />

        <label>Last name</label>
        <input name="lastName" required />

        <label>Login</label>
        <input name="login" required />

        <label>Email</label>
        <input type="email" name="email" required />

        <label>Password</label>
        <input type="password" name="password" required />

        <label>Repeat password</label>
        <input type="password" name="passwordRepeat" required />

        <button type="submit">Sign up</button>
    </form>

    <p class="error"><%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %></p>
</div>
</body>
</html>
