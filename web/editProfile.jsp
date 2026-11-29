<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Student Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <header>
        <h1>✏️ Edit Student Profile 🦋</h1>
        <p>☁️ Update your personal information here! ☁️</p>
    </header>

    <nav>
        <a href="index.html">🏠 Home</a>
        <a href="ProfileServlet?action=list">📋 View Profiles</a>
    </nav>

    <h2>💙 Update Your Information</h2>

    <form action="ProfileServlet" method="POST">

        <input type="hidden" name="action" value="update">

        <label>🎓 Student ID</label>
        <input type="text"
               name="studentID"
               value="${profile.studentID}"
               readonly>

        <label>👤 Full Name</label>
        <input type="text"
               name="name"
               value="${profile.name}"
               required>

        <label>📚 Programme</label>
        <input type="text"
               name="programme"
               value="${profile.programme}"
               required>

        <label>📧 Email Address</label>
        <input type="email"
               name="email"
               value="${profile.email}"
               required>

        <label>🎨 Hobbies</label>
        <input type="text"
               name="hobbies"
               value="${profile.hobbies}"
               required>

        <label>💬 Self Introduction</label>
        <textarea name="introduction"
                  rows="5"
                  required>${profile.introduction}</textarea>

        <br><br>

        <button type="submit">
            💾 Update Profile
        </button>

        <a href="ProfileServlet?action=list">
            <button type="button" class="clear-btn">
                ↩️ Cancel
            </button>
        </a>

    </form>

    <footer>
        <p>🦋 Student Profile Management System ☁️</p>
        <p>Made with 💙</p>
    </footer>

</div>

</body>
</html>