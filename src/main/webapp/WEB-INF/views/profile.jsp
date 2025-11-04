<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="model.User" %>
<%
    Integer me = (Integer) session.getAttribute("userId");
    if (me == null) { response.sendRedirect("login"); return; }
    User u = (User) request.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Profile</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="profile-container">
    <div class="profile-header">
        <a href="users" class="back-btn">←</a>
        <h2>Profile</h2>
    </div>

    <form action="profile" method="post" enctype="multipart/form-data">
        <img id="avatarImg" class="avatar-large" src="<%=u.getAvatarUrl()%>" onerror="this.src='/avatars/default.png'">
        <label class="avatar-change-btn">
            Change photo
            <input type="file" name="avatar" id="avatar" accept="image/*" hidden>
        </label>

        <div class="form-field">
            <label>First name</label>
            <input class="input" name="firstName" value="<%=u.getFirstName()%>" required>
        </div>
        <div class="form-field">
            <label>Last name</label>
            <input class="input" name="lastName" value="<%=u.getLastName()%>" required>
        </div>
        <div class="form-field">
            <label>Username</label>
            <input class="input" name="login" value="<%=u.getLogin()%>" required>
        </div>
        <div class="form-field">
            <label>Email</label>
            <input class="input" type="email" name="email" value="<%=u.getEmail()%>" required>
        </div>

        <button class="btn save-btn">Save</button>
    </form>
</div>

<button class="theme-toggle" onclick="toggleTheme()">🌙 / ☀️</button>
<script src="../js/theme.js"></script>
<script>
    document.getElementById('avatar')?.addEventListener('change', (e)=>{
        const f = e.target.files[0]; if(!f) return;
        document.getElementById('avatarImg').src = URL.createObjectURL(f);
    });
</script>
</body>
</html>
