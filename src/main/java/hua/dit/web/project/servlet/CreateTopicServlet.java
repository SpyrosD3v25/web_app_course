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
import hua.dit.web.project.util.ServletUtil;

@WebServlet("/api/topics")
public class CreateTopicServlet extends HttpServlet {

    private final TopicDao topicDao = new TopicDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            ServletUtil.sendResponseData(
                    new TopicResponse(false, "You must log in first."),
                    response
            );
            return;
        }

        TopicRequest topicRequest = ServletUtil.getRequestData(
                TopicRequest.class,
                request
        );

        String name = clean(topicRequest.name());
        String description = clean(topicRequest.description());

        if (name.isBlank() || description.isBlank()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            ServletUtil.sendResponseData(
                    new TopicResponse(false, "Topic name and description are required."),
                    response
            );
            return;
        }

        try {
            boolean created = topicDao.create(name, description);

            ServletUtil.sendResponseData(
                    new TopicResponse(
                            created,
                            created ? "Topic created successfully." : "Topic was not created."
                    ),
                    response
            );

        } catch (SQLException exception) {
            response.setStatus(HttpServletResponse.SC_CONFLICT);

            ServletUtil.sendResponseData(
                    new TopicResponse(false, "Topic name already exists."),
                    response
            );
        }
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }

    public record TopicRequest(String name, String description) {
    }

    public record TopicResponse(boolean success, String message) {
    }
}