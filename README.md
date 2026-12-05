# STUDENT PROFILE MANAGEMENT SYSTEM

## 1. Introduction

The Student Profile Management System is a web-based application developed to help students manage and organize their personal information in a more systematic and convenient way. This system allows students to register their personal details, store their information in a database, and view their profiles through a web browser. The main purpose of developing this system is to make the process of managing student information easier, faster, and more organized compared to keeping records manually.

This application provides a simple and user-friendly interface that allows users to interact with the system easily. It is designed with a cheerful blue aesthetic theme, including a decorative background image and emojis to make the application look more attractive and interesting.

## 2. Project Objectives

The objectives of developing the Student Profile Management System are:

1. To develop a web-based application that allows students to register and manage their personal information.
2. To provide a systematic way to store student information using a database.
3. To allow users to view and search for student profiles easily.
4. To provide editing and deleting functions so that student information can be updated or removed when necessary.
5. To create a simple, attractive, and user-friendly interface for students.

## 3. Technologies Used

The following technologies and software are used to develop this system:

- **HTML:** Used to create the structure and content of the web pages.
- **CSS:** Used to design the appearance, layout, colours, buttons, and background of the application.
- **Java Servlet:** Used to process user requests and manage communication between the web pages and database.
- **JavaServer Pages (JSP):** Used to display student profile information dynamically.
- **JavaDB (Derby Database):** Used to store and manage student personal information.
- **NetBeans IDE:** Used as the main development environment for writing and managing the source code.
- **GlassFish Server:** Used to deploy and run the web application.

## 4. System Features

The Student Profile Management System provides several features to help users manage student information.

### 4.1 Add Student Profile

Users can register their personal information through a registration form. The form requires users to enter their Student ID, Full Name, Programme, Email, Hobbies, and Self Introduction. After submitting the form, the information will be saved in the database.

### 4.2 View Student Profiles

Users can view the list of registered student profiles through the View All Profiles page. The system displays important information such as Student ID, Name, Programme, Email, Hobbies, and Introduction in a table format.

### 4.3 Search Student Profile

The search function allows users to find a particular student profile using the Student ID or Name. This feature helps users find specific information without having to check the entire list manually.

### 4.4 Edit Student Profile

Users can edit their existing profile information when there are changes or incorrect details. The updated information will be saved in the database so that the latest student information can be displayed.

### 4.5 Delete Student Profile

Users can delete student profiles that are no longer needed. This function helps keep the student records organized and allows unnecessary information to be removed from the system.

## 5. Database Information

The system uses JavaDB (Apache Derby) as its database to store student profile information. The database is named **StudentProfilesDB**, and the main table used in this application is **PROFILE**.

The PROFILE table contains the following columns:

| Column Name | Description |
|---|---|
| STUDENTID | Student identification number |
| NAME | Student full name |
| PROGRAMME | Student academic programme |
| EMAIL | Student email address |
| HOBBIES | Student hobbies and interests |
| INTRODUCTION | Student self introduction |

The database allows the system to store, retrieve, update, and delete student information when users perform the related operations.

## 6. User Interface Design

The application uses a blue pastel theme with a decorative sky background to create a cheerful and comfortable appearance. The design includes simple navigation links, readable text, organised forms, and colourful buttons.

Emojis are also included in selected headings and buttons to make the interface more attractive and friendly. The CSS stylesheet is used to maintain a consistent design across the different pages of the application.

## 7. How to Run the Application

Follow these steps to run the Student Profile Management System:

1. Open NetBeans IDE.
2. Open the ProfileManagementSystem project.
3. Make sure the JavaDB database server is running.
4. Check that the StudentProfilesDB database is available.
5. Start the GlassFish Server.
6. Right-click the project and select Run.
7. Wait for the application to open in the web browser.
8. Register a student profile and test the available system features.

## 8. Conclusion

In conclusion, the Student Profile Management System provides a simple and organised way to manage student personal information through a web-based application. The system allows users to add, view, search, edit, and delete student profiles using a database. Through this project, the development process provides practical experience in using HTML, CSS, Java Servlet, JSP, and JavaDB to build a web application.

Overall, this project helps improve the understanding of web application development, database connectivity, and the relationship between the user interface, server-side processing, and database management. The system is designed to be easy to use and provides a convenient way to manage student profile information.
