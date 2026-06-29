<%
request.setAttribute("pageTitle", "Update Password");

String currentUsername = "";
if (session.getAttribute("username") != null) {
    currentUsername = session.getAttribute("username").toString();
}
%>

<%@ include file="/WEB-INF/jsp/header.jsp" %>
<%@ include file="/WEB-INF/jsp/navbar.jsp" %>

<main class="container">
    <section class="card">
        <h2>Update Password</h2>

        <% if (!currentUsername.isBlank()) { %>
            <p class="muted">Current user: <strong><%= currentUsername %></strong></p>
        <% } else { %>
            <p class="muted">Current user: not logged in</p>
        <% } %>

        <form id="password-update-form"
              class="form"
              action="<%= request.getContextPath() %>/update-password"
              method="post"
              novalidate>

            <div class="form-group">
                <label for="username">Username</label>
                <input id="username"
                       name="username"
                       type="text"
                       value="<%= currentUsername %>"
                       autocomplete="username"
                       required>
            </div>

            <div class="form-group">
                <label for="currentPassword">Existing password</label>
                <input id="currentPassword"
                       name="currentPassword"
                       type="password"
                       autocomplete="current-password"
                       required>
            </div>

            <div class="form-group">
                <label for="newPassword">New password</label>
                <input id="newPassword"
                       name="newPassword"
                       type="password"
                       autocomplete="new-password"
                       required>
            </div>

            <div class="form-group">
                <label for="repeatedPassword">New password again</label>
                <input id="repeatedPassword"
                       name="repeatedPassword"
                       type="password"
                       autocomplete="new-password"
                       required>
            </div>

            <div class="form-group">
                <label for="confirmedPassword">New password one more time</label>
                <input id="confirmedPassword"
                       name="confirmedPassword"
                       type="password"
                       autocomplete="new-password"
                       required>
            </div>

            <p id="form-error" class="error" role="alert"></p>

            <button type="submit">Update password</button>
        </form>
    </section>
</main>

<script src="<%= request.getContextPath() %>/js/password-update.js"></script>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>