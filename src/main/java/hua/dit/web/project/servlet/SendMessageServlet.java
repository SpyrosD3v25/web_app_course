package hua.dit.web.project.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import hua.dit.web.project.dao.TopicDao;
import hua.dit.web.project.dao.MessageDao;

@WebServlet("/send-message")
public class SendMessageServlet extends HttpServlet {

    private final TopicDao topicDao = new TopicDao();
    private final MessageDao messageDao = new MessageDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (currentUserId(request) == null) {
            redirectToLogin(request, response);
            return;
        }

        try {
            renderForm(request, response, null);
        } catch (SQLException exception) {
            throw new ServletException("Could not load topics", exception);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Integer userId = currentUserId(request);

        if (userId == null) {
            redirectToLogin(request, response);
            return;
        }

        String topicIdValue = request.getParameter("topicId");
        String message = request.getParameter("message");

        try {
            if (topicIdValue.isBlank() || message.isBlank()) {
                renderForm(request, response, "Choose a topic and write a message.");
                return;
            }

            int topicId;

            try {
                topicId = Integer.parseInt(topicIdValue);
            } catch (NumberFormatException exception) {
                renderForm(request, response, "Invalid topic.");
                return;
            }

            int messageCount = messageDao.createAndCount(topicId, userId, message);

            request.setAttribute("pageTitle", "Message Saved");
            request.setAttribute("title", "Message saved");
            request.setAttribute(
                    "message",
                    "This topic now contains " + messageCount + " message(s)."
            );
            request.setAttribute("backPath", request.getContextPath() + "/send-message");
            request.setAttribute("backLabel", "Send another message");

            request.getRequestDispatcher("/WEB-INF/jsp/result.jsp")
                    .forward(request, response);

        } catch (SQLException exception) {
            throw new ServletException("Could not save message", exception);
        }
    }

    private void renderForm(
            HttpServletRequest request,
            HttpServletResponse response,
            String error
    ) throws SQLException, ServletException, IOException {

        request.setAttribute("pageTitle", "Send Message");
        request.setAttribute("topics", topicDao.findAll());
        request.setAttribute("error", error);

        request.getRequestDispatcher("/WEB-INF/jsp/send-message.jsp")
                .forward(request, response);
    }

    private static Integer currentUserId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session == null) {
            return null;
        }

        Object value = session.getAttribute("userId");

        return value instanceof Integer userId ? userId : null;
    }

    private static void redirectToLogin(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}