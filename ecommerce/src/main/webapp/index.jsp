<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Ecommerce Home</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f5f7fa;
}

.home-card{
    padding:40px;
    border-radius:10px;
    background:white;
    box-shadow:0 4px 15px rgba(0,0,0,0.1);
    text-align:center;
}
</style>

</head>

<body>
<jsp:include page="navbar.jsp" />
<div class="container-fluid mt-5">

    <h1 class="text-center mb-5">Welcome to Ecommerce Website</h1>

    <div class="row g-4">

        <!-- Login Section -->
        <div class="col-md-4">
            <div class="home-card">
                <h3 class="mb-3">User Login</h3>
                <p>Login to access your account.</p>
                <a href="login.jsp" class="btn btn-success">Login</a>
            </div>
        </div>

        <!-- Register Section -->
        <div class="col-md-4">
            <div class="home-card">
                <h3 class="mb-3">New User</h3>
                <p>Create a new account.</p>
                <a href="user/register.jsp" class="btn btn-success">Register</a>
            </div>
        </div>

        <!-- Products Section -->
        <div class="col-md-4">
            <div class="home-card">
                <h3 class="mb-3">View Products</h3>
                <p>Browse available products.</p>
                <a href="products" class="btn btn-success">View Products</a>
            </div>
        </div>

    </div>

</div>

</body>
</html>