package controller;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.ProfileBean;
import util.DBConnection;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    // SAVE, UPDATE AND DELETE
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        // SAVE PROFILE
        if ("save".equals(action)) {

            ProfileBean profile = new ProfileBean();

            profile.setStudentID(request.getParameter("studentID"));
            profile.setName(request.getParameter("name"));
            profile.setProgramme(request.getParameter("programme"));
            profile.setEmail(request.getParameter("email"));
            profile.setHobbies(request.getParameter("hobbies"));
            profile.setIntroduction(request.getParameter("introduction"));

            String sql = "INSERT INTO Profile "
                    + "(studentID, name, programme, email, hobbies, introduction) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, profile.getStudentID());
                ps.setString(2, profile.getName());
                ps.setString(3, profile.getProgramme());
                ps.setString(4, profile.getEmail());
                ps.setString(5, profile.getHobbies());
                ps.setString(6, profile.getIntroduction());

                ps.executeUpdate();

                request.setAttribute("profile", profile);

                request.getRequestDispatcher("profile.jsp")
                       .forward(request, response);

            } catch (SQLException e) {

                throw new ServletException(
                    "Unable to save profile: " + e.getMessage(), e
                );
            }

        // UPDATE PROFILE
        } else if ("update".equals(action)) {

            String sql = "UPDATE Profile SET "
                    + "name = ?, programme = ?, email = ?, "
                    + "hobbies = ?, introduction = ? "
                    + "WHERE studentID = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, request.getParameter("name"));
                ps.setString(2, request.getParameter("programme"));
                ps.setString(3, request.getParameter("email"));
                ps.setString(4, request.getParameter("hobbies"));
                ps.setString(5, request.getParameter("introduction"));
                ps.setString(6, request.getParameter("studentID"));

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect(
                        request.getContextPath()
                        + "/ProfileServlet?action=list&message=updated"
                    );
                } else {
                    response.sendRedirect(
                        request.getContextPath()
                        + "/ProfileServlet?action=list&message=notfound"
                    );
                }

            } catch (SQLException e) {

                throw new ServletException(
                    "Unable to update profile: " + e.getMessage(), e
                );
            }

        // DELETE PROFILE
        } else if ("delete".equals(action)) {

            String studentID = request.getParameter("studentID");

            String sql = "DELETE FROM Profile WHERE studentID = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, studentID);

                ps.executeUpdate();

                response.sendRedirect(
                    request.getContextPath()
                    + "/ProfileServlet?action=list&message=deleted"
                );

            } catch (SQLException e) {

                throw new ServletException(
                    "Unable to delete profile: " + e.getMessage(), e
                );
            }
        }
    }

    // VIEW, SEARCH AND EDIT
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("list".equals(action)) {

            displayProfiles(request, response, null);

        } else if ("search".equals(action)) {

            String keyword = request.getParameter("keyword");

            displayProfiles(request, response, keyword);

        } else if ("edit".equals(action)) {

            getProfileForEdit(request, response);

        } else {

            response.sendRedirect("index.html");
        }
    }

    // DISPLAY ALL PROFILES AND SEARCH
    private void displayProfiles(HttpServletRequest request,
            HttpServletResponse response, String keyword)
            throws ServletException, IOException {

        List<ProfileBean> profiles = new ArrayList<>();

        String sql;

        if (keyword == null || keyword.trim().isEmpty()) {

            sql = "SELECT * FROM Profile ORDER BY studentID";

        } else {

            sql = "SELECT * FROM Profile "
                + "WHERE LOWER(studentID) LIKE ? "
                + "OR LOWER(name) LIKE ? ORDER BY studentID";
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (keyword != null && !keyword.trim().isEmpty()) {

                String search =
                    "%" + keyword.trim().toLowerCase() + "%";

                ps.setString(1, search);
                ps.setString(2, search);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ProfileBean profile = new ProfileBean();

                    profile.setStudentID(rs.getString("studentID"));
                    profile.setName(rs.getString("name"));
                    profile.setProgramme(rs.getString("programme"));
                    profile.setEmail(rs.getString("email"));
                    profile.setHobbies(rs.getString("hobbies"));
                    profile.setIntroduction(rs.getString("introduction"));

                    profiles.add(profile);
                }
            }

            request.setAttribute("profiles", profiles);
            request.setAttribute("keyword", keyword);
            request.setAttribute("message",
                    request.getParameter("message"));

            request.getRequestDispatcher("viewProfile.jsp")
                   .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to retrieve profiles: " + e.getMessage(), e
            );
        }
    }

    // GET PROFILE DATA FOR EDITING
    private void getProfileForEdit(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String studentID = request.getParameter("studentID");

        String sql = "SELECT * FROM Profile WHERE studentID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentID);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    ProfileBean profile = new ProfileBean();

                    profile.setStudentID(rs.getString("studentID"));
                    profile.setName(rs.getString("name"));
                    profile.setProgramme(rs.getString("programme"));
                    profile.setEmail(rs.getString("email"));
                    profile.setHobbies(rs.getString("hobbies"));
                    profile.setIntroduction(rs.getString("introduction"));

                    request.setAttribute("profile", profile);

                    request.getRequestDispatcher("editProfile.jsp")
                           .forward(request, response);

                } else {

                    response.sendRedirect(
                        request.getContextPath()
                        + "/ProfileServlet?action=list&message=notfound"
                    );
                }
            }

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to find profile: " + e.getMessage(), e
            );
        }
    }
}