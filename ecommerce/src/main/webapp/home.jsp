<%@ page import="com.model.User" %>

<%
User user = (User)session.getAttribute("user");

if(user == null){
    response.sendRedirect("user/login.jsp");
}
%>

<html>
<body>
<jsp:include page="navbar.jsp" />

<h2>Welcome <%=user.getName()%></h2>

<h3>Login Successful</h3>

<a href="products">View Products</a>

</body>
</html>