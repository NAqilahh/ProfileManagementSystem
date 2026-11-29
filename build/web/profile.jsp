<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Profile Saved 💙</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <header>
        <h1>🎉 Profile Successfully Saved! 🦋</h1>
        <p>☁️ Your personal information has been saved successfully! 🌷</p>
    </header>

    <div class="profile-card">

        <h2>💙 ${profile.name} 🌸</h2>

        <p>🎓 <b>Student ID:</b> ${profile.studentID}</p>

        <p>📚 <b>Programme:</b> ${profile.programme}</p>

        <p>📧 <b>Email:</b> ${profile.email}</p>

        <p>🎨 <b>Hobbies:</b> ${profile.hobbies}</p>

        <p>💬 <b>Introduction:</b> ${profile.introduction}</p>

    </div>

    <br>

    <a href="index.html">🏠 Back to Home</a>

    <br><br>

    <a href="ProfileServlet?action=list">📋 View All Profiles</a>

    <footer>
        <p>🦋 Made with Love 💙 ☁️</p>
    </footer>

</div>

</body>
</html>