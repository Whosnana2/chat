<%@ page import="java.util.List" %>
<%@ page import="model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Users</title>
    <link rel="stylesheet" href="css/style.css"/>
</head>
<body>
<div class="topbar">
    <a href="users">Users</a>
    <a href="profile">Profile</a>
    <a href="logout">Logout</a>
</div>

<h2>Contacts</h2>

<ul class="user-list">
    <%
        List<User> users = (List<User>) request.getAttribute("users");
        for (User u : users) {
    %>
    <li>
        <%= u.getFirstName() %> <%= u.getLastName() %>
        (<%= u.getLogin() %>)
        <a class="chat-link" href="chat.jsp?with=<%=u.getId()%>">Chat</a>
    </li>
    <%
        }
    %>
</ul>

</body>
</html>
