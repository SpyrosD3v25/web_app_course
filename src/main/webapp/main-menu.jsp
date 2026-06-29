<%
if (session.getAttribute("userId") == null) {
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}

request.setAttribute("pageTitle", "Main Menu");

String username = String.valueOf(session.getAttribute("username"));
%>

<%@ include file="/WEB-INF/jsp/header.jsp" %>
<%@ include file="/WEB-INF/jsp/navbar.jsp" %>

<main class="container">
    <section class="card">
        <h1>Main Menu</h1>

        <p>
            Logged in as:
            <strong><%= username %></strong>
        </p>

        <div class="actions">
            <a class="button" href="<%= request.getContextPath() %>/send-message">
                Send message
            </a>

            <br>

            <a class="button button-secondary"
            href="<%= request.getContextPath() %>/new-topic.jsp">
                Create topic
            </a>
        </div>
    </section>
</main>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>