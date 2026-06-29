package hua.dit.web.project.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.OptionalInt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import hua.dit.web.project.dao.UserDao;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username.isBlank() || password.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=missing");
            return;
        }

        try {
            OptionalInt userId = userDao.authenticate(username, password);

            if (userId.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/login.jsp?error=invalid");
                return;
            }

            HttpSession session = request.getSession(true);
            session.setAttribute("userId", userId.getAsInt());
            session.setAttribute("username", username);

            response.sendRedirect(request.getContextPath() + "/main-menu.jsp");

        } catch (SQLException exception) {
            throw new ServletException("Could not authenticate user", exception);
        }
    }
}