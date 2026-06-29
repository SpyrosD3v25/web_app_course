<%
boolean loggedIn = session.getAttribute("userId") != null;
String contextPath = request.getContextPath();
%>

<nav class="navbar">
    <a href="<%= contextPath %>/index.jsp">Home</a>

    <% if (loggedIn) { %>
        <a href="<%= contextPath %>/main-menu.jsp">Main Menu</a>
        <a href="<%= contextPath %>/password-update.jsp">Update Password</a>
    <% } else { %>
        <a href="<%= contextPath %>/login.jsp">Login</a>
        <a href="<%= contextPath %>/password-update.jsp">Update Password</a>
    <% } %>
</nav>