package hua.dit.web.project.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import hua.dit.web.project.dao.UserDao;

@WebServlet("/update-password")
public class UpdatePasswordServlet extends HttpServlet {

    private final UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String repeatedPassword = request.getParameter("repeatedPassword");
        String confirmedPassword = request.getParameter("confirmedPassword");

        String validationError = validate(
                username,
                currentPassword,
                newPassword,
                repeatedPassword,
                confirmedPassword
        );

        if (validationError != null) {
            request.setAttribute("title", "Password was not updated");
            request.setAttribute("message", validationError);

            request.getRequestDispatcher("/WEB-INF/jsp/result.jsp")
                    .forward(request, response);
            return;
        }

        try {
            boolean updated = userDao.updatePassword(
                    username,
                    currentPassword,
                    newPassword
            );

            if (updated) {
                request.setAttribute("title", "Password updated");
                request.setAttribute("message", "You can now log in with the new password.");
            } else {
                request.setAttribute("title", "Password was not updated");
                request.setAttribute("message",
                        "The username and existing password combination was not found.");
            }

            request.getRequestDispatcher("/WEB-INF/jsp/result.jsp")
                    .forward(request, response);

        } catch (SQLException exception) {
            throw new ServletException("Could not update password", exception);
        }
    }

    private static String validate(String username, String currentPassword, String newPassword,
                                   String repeatedPassword, String confirmedPassword) {
        if (username.isBlank() || currentPassword.isBlank() || newPassword.isBlank()
                || repeatedPassword.isBlank() || confirmedPassword.isBlank()) {
            return "All fields are required.";
        }
        if (!newPassword.equals(repeatedPassword) || !newPassword.equals(confirmedPassword)) {
            return "The new password must be typed the same way in all three fields.";
        }
        if (newPassword.equals(currentPassword)) {
            return "The new password must be different from the existing password.";
        }
        if (newPassword.length() <= 6) {
            return "The new password must be longer than 6 characters.";
        }
        if (!newPassword.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]+$")) {
            return "The new password must contain only letters and digits, with at least one of each.";
        }
        return null;
    }
}
