<%@ page import="model.User" %>
<%
    User me = (User) request.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Profile</title>
    <link rel="stylesheet" href="css/style.css"/>
</head>
<body>

<div class="topbar">
    <a href="users">Users</a>
    <a href="profile">Profile</a>
    <a href="logout">Logout</a>
</div>

<div class="card">
    <h2>Your Profile</h2>
    <form method="post" action="profile">
        <label>First name</label>
        <input name="firstName" value="<%= me.getFirstName() %>" required />

        <label>Last name</label>
        <input name="lastName" value="<%= me.getLastName() %>" required />

        <label>Login</label>
        <input name="login" value="<%= me.getLogin() %>" required />

        <label>Email</label>
        <input type="email" name="email" value="<%= me.getEmail() %>" required />

        <button type="submit">Save</button>
    </form>

    <p class="msg"><%= request.getAttribute("msg") != null ? request.getAttribute("msg") : "" %></p>
</div>

</body>
</html>
