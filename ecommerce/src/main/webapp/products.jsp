<%@ page import="java.util.*,com.model.Product" %>

<!DOCTYPE html>
<html>
<head>
<title>Products</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f5f7fa;
}

.product-card{
    box-shadow:0 4px 15px rgba(0,0,0,0.1);
    border-radius:10px;
}

.product-img{
    height:200px;
    object-fit:cover;
}
</style>

</head>

<body>
<jsp:include page="navbar.jsp" />
<div class="container mt-5">

<h2 class="text-center mb-4">Available Products</h2>

<div class="row g-4">

<%
List<Product> products = (List<Product>)request.getAttribute("products");

for(Product p : products){
%>

<div class="col-md-4 col-lg-3">

<div class="card product-card h-100">

<img src="images/<%=p.getImage()%>" class="card-img-top product-img">

<div class="card-body text-center">

<h5 class="card-title"><%=p.getName()%></h5>

<p class="card-text"><%=p.getDescription()%></p>

<p class="fw-bold">Price: ₹<%=p.getPrice()%></p>

<form action="AddToCartServlet" method="post">

<input type="hidden" name="productId" value="<%=p.getProductId()%>">

<button type="submit" class="btn btn-success">
Add to Cart
</button>

</form>

</div>

</div>

</div>

<%
}
%>

</div>

<div class="text-center mt-4">

<a href="CartServlet" class="btn btn-primary">
View Cart
</a>

</div>

</div>

</body>
</html>