<%
request.setAttribute("pageTitle", "Home");
%>

<%@ include file="/WEB-INF/jsp/header.jsp" %>
<%@ include file="/WEB-INF/jsp/navbar.jsp" %>

<main class="container">
    <section class="card">
        <h1>Welcome to my project!</h1>
        <p>Web Technologies and Applications Project</p>

        <div class="actions">
            <a class="button" href="<%= request.getContextPath() %>/password-update.jsp">
                Update password
            </a>
            <br>
            <a class="button button-secondary" href="<%= request.getContextPath() %>/login.jsp">
                Login
            </a>
        </div>
    </section>
</main>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>