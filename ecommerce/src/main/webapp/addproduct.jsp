<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Product</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f5f7fa;
}

.product-card{
    max-width:600px;
    margin:auto;
    margin-top:70px;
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

    <div class="product-card">

        <h2 class="text-center mb-4">Add Product</h2>

        <form action="AddProductServlet" method="post">

            <div class="mb-3">
                <label class="form-label">Name</label>
                <input type="text" name="name" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Description</label>
                <input type="text" name="description" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Price</label>
                <input type="text" name="price" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Stock</label>
                <input type="text" name="stock" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Image</label>
                <input type="text" name="image" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Category Id</label>
                <input type="text" name="categoryId" class="form-control">
            </div>

            <div class="d-grid">
                <button type="submit" class="btn btn-success">Add Product</button>
            </div>

        </form>

    </div>

</div>

</body>
</html>