<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<title>User Login</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f5f7fa;
}

.login-card{
    max-width:500px;
    margin:auto;
    margin-top:80px;
    padding:30px;
    border-radius:10px;
    box-shadow:0 4px 15px rgba(0,0,0,0.1);
    background:white;
}
</style>

</head>

<body>
<jsp:include page="navbar.jsp" />
<div class="container">

    <div class="login-card">

        <h2 class="text-center mb-4">User Login</h2>

        <form action="LoginServlet" method="post">

            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control" required>
            </div>

            <div class="d-grid">
                <input type="submit" value="Login" class="btn btn-success">
            </div>

        </form>

        <div class="text-center mt-3">
            <a href="register.jsp">New User? Register Here</a>
        </div>

    </div>

</div>

</body>
</html>