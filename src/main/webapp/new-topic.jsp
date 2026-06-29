<%
if (session.getAttribute("userId") == null) {
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}

request.setAttribute("pageTitle", "Create Topic");
%>

<%@ include file="/WEB-INF/jsp/header.jsp" %>
<%@ include file="/WEB-INF/jsp/navbar.jsp" %>

<main class="container">
    <section class="card">
        <h1>Create Topic</h1>
        <p class="muted">Create a discussion topic.</p>

        <form id="new-topic-form" class="form">
            <div class="form-group">
                <label for="name">Topic name</label>
                <input id="name" name="name" type="text" required>
            </div>

            <div class="form-group">
                <label for="description">Description</label>
                <textarea id="description"
                          name="description"
                          rows="6"
                          required></textarea>
            </div>

            <p id="form-result" class="error" role="alert"></p>

            <button type="submit">Create topic</button>
        </form>
    </section>
</main>

<script src="<%= request.getContextPath() %>/js/new-topic.js"></script>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>