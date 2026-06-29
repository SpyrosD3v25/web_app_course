<%
request.setAttribute("pageTitle", "Login");

String error = request.getParameter("error");
%>

<%@ include file="/WEB-INF/jsp/header.jsp" %>
<%@ include file="/WEB-INF/jsp/navbar.jsp" %>

<main class="container">
    <section class="card">
        <h1>Login</h1>
        <p class="muted">Enter your username and password.</p>

        <% if ("missing".equals(error)) { %>
            <p class="error">Username and password are required.</p>
        <% } else if ("invalid".equals(error)) { %>
            <p class="error">Invalid username or password.</p>
        <% } %>

        <form id="login-form"
              class="form"
              action="<%= request.getContextPath() %>/login"
              method="post"
              novalidate>

            <div class="form-group">
                <label for="username">Username</label>
                <input id="username"
                       name="username"
                       type="text"
                       autocomplete="username"
                       required>
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <input id="password"
                       name="password"
                       type="password"
                       autocomplete="current-password"
                       required>
            </div>

            <p id="form-error" class="error" role="alert"></p>

            <button type="submit">Login</button>
        </form>
    </section>
</main>

<script src="<%= request.getContextPath() %>/js/login.js"></script>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>