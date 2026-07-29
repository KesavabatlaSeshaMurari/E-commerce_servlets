<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<title>User Registration</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f5f7fa;
}

.register-card{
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
<jsp:include page="../navbar.jsp" />
<div class="container">
    
    <div class="register-card">

        <h2 class="text-center mb-4">User Registration</h2>

        <form action="../RegisterServlet" method="post">

            <div class="mb-3">
                <label class="form-label">Name</label>
                <input type="text" name="name" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Phone</label>
                <input type="text" name="phone" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Address</label>
                <textarea name="address" class="form-control" rows="3"></textarea>
            </div>

            <div class="d-grid">
                <input type="submit" value="Register" class="btn btn-success">
            </div>

        </form>

    </div>

</div>

</body>
</html>