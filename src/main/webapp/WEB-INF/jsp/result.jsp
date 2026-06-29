<%
String title = String.valueOf(request.getAttribute("title"));
String message = String.valueOf(request.getAttribute("message"));

String backPath = (String) request.getAttribute("backPath");
String backLabel = (String) request.getAttribute("backLabel");

if (backPath == null) {
    backPath = request.getContextPath() + "/index.jsp";
}

if (backLabel == null) {
    backLabel = "Back to home";
}
%>

<%@ include file="/WEB-INF/jsp/header.jsp" %>
<%@ include file="/WEB-INF/jsp/navbar.jsp" %>

<main class="container">
    <section class="card">
        <h1><%= title %></h1>
        <p><%= message %></p>

        <a class="button" href="<%= backPath %>">
            <%= backLabel %>
        </a>
    </section>
</main>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>