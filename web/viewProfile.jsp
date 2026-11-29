<%@page import="java.net.URLEncoder"%>
<%@page import="java.util.List"%>
<%@page import="model.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    List<ProfileBean> profiles =
        (List<ProfileBean>) request.getAttribute("profiles");

    String keyword = (String) request.getAttribute("keyword");
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Profiles</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <header>
        <h1>📋 Student Profiles 🦋</h1>
        <p>☁️ Manage Your Student Information ☁️</p>
    </header>

    <nav>
        <a href="index.html">🏠 Home</a>
        <a href="ProfileServlet?action=list">📋 View Profiles</a>
    </nav>

    <h2>💙 Student Profile List</h2>

    <% if ("updated".equals(message)) { %>
        <div class="success-message">
            🎉 Profile updated successfully!
        </div>
    <% } else if ("deleted".equals(message)) { %>
        <div class="success-message">
            🗑️ Profile deleted successfully!
        </div>
    <% } else if ("notfound".equals(message)) { %>
        <div class="error-message">
            ❗ Student profile not found.
        </div>
    <% } %>

    <!-- SEARCH FORM -->
    <form action="ProfileServlet" method="GET">

        <input type="hidden" name="action" value="search">

        <label>🔍 Search Student</label>

        <div class="search-box">

            <input type="text"
                   name="keyword"
                   placeholder="Enter Student ID or Name"
                   value="<%= keyword == null ? "" : keyword %>">

            <button type="submit">🔍 Search</button>

        </div>

    </form>

    <a href="ProfileServlet?action=list">
        <button type="button">📋 Show All Profiles</button>
    </a>

    <a href="index.html">
        <button type="button" class="clear-btn">🏠 Back to Home</button>
    </a>

    <br><br>

    <!-- PROFILE TABLE -->
    <table>

        <tr>
            <th>Student ID</th>
            <th>Name</th>
            <th>Programme</th>
            <th>Email</th>
            <th>Hobbies</th>
            <th>Introduction</th>
            <th>Actions</th>
        </tr>

        <%
            if (profiles != null && !profiles.isEmpty()) {

                for (ProfileBean p : profiles) {
        %>

        <tr>

            <td><%= p.getStudentID() %></td>

            <td><%= p.getName() %></td>

            <td><%= p.getProgramme() %></td>

            <td><%= p.getEmail() %></td>

            <td><%= p.getHobbies() %></td>

            <td><%= p.getIntroduction() %></td>

            <td>

                <!-- EDIT BUTTON -->
                <a class="edit-btn"
                   href="ProfileServlet?action=edit&studentID=<%= URLEncoder.encode(p.getStudentID(), "UTF-8") %>">
                    ✏️ Edit
                </a>

                <br><br>

                <!-- DELETE BUTTON -->
                <form action="ProfileServlet" method="POST"
                      onsubmit="return confirm('Are you sure you want to delete this profile?');">

                    <input type="hidden" name="action" value="delete">

                    <input type="hidden"
                           name="studentID"
                           value="<%= p.getStudentID() %>">

                    <button type="submit" class="delete-btn">
                        🗑️ Delete
                    </button>

                </form>

            </td>

        </tr>

        <%
                }

            } else {
        %>

        <tr>
            <td colspan="7">
                ☁️ No student profiles found. ☁️
            </td>
        </tr>

        <%
            }
        %>

    </table>

    <footer>
        <p>🦋 Student Profile Management System ☁️</p>
        <p>Made with 💙</p>
    </footer>

</div>

</body>
</html>