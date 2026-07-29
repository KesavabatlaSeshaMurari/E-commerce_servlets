<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f5f7fa;
}

.dashboard-card{
    max-width:500px;
    margin:auto;
    margin-top:100px;
    padding:35px;
    border-radius:10px;
    background:white;
    box-shadow:0 4px 15px rgba(0,0,0,0.1);
}
</style>

</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">

    <div class="dashboard-card text-center">

        <h2 class="mb-4">Admin Dashboard</h2>

        <div class="d-grid gap-3">

            <a href="addproduct.jsp" class="btn btn-success">
                Add Product
            </a>

            <a href="ProductServlet" class="btn btn-primary">
                Manage Products
            </a>

            <a href="OrderHistoryServlet" class="btn btn-dark">
                View Orders
            </a>

        </div>

    </div>

</div>

</body>
</html>