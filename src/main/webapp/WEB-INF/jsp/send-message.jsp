<%@ page import="java.util.List" %>
<%@ page import="hua.dit.web.project.Topic" %>

<%
@SuppressWarnings("unchecked")
List<Topic> topics = (List<Topic>) request.getAttribute("topics");

String error = (String) request.getAttribute("error");
%>

<%@ include file="/WEB-INF/jsp/header.jsp" %>
<%@ include file="/WEB-INF/jsp/navbar.jsp" %>

<main class="container">
    <section class="card">
        <h1>Send Message</h1>
        <p class="muted">Choose a topic and post your message.</p>

        <% if (error != null) { %>
            <p class="error"><%= error %></p>
        <% } %>

        <form class="form"
              action="<%= request.getContextPath() %>/send-message"
              method="post">

            <div class="form-group">
                <label for="topicId">Topic</label>

                <select id="topicId" name="topicId" required>
                    <option value="">Choose a topic</option>

                    <% for (Topic topic : topics) { %>
                        <option value="<%= topic.id() %>">
                            <%= topic.name() %>
                        </option>
                    <% } %>
                </select>
            </div>

            <div class="form-group">
                <label for="message">Message</label>

                <textarea id="message"
                          name="message"
                          rows="6"
                          required></textarea>
            </div>

            <button type="submit">Send message</button>
        </form>
    </section>
</main>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>