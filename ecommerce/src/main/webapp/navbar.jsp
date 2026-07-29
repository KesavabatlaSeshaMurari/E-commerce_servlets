<%@ page language="java" %>

<!-- Bootstrap Navbar -->

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">

<div class="container-fluid">

<a class="navbar-brand" href="index.jsp">Ecommerce</a>

<button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
<span class="navbar-toggler-icon"></span>
</button>

<div class="collapse navbar-collapse" id="navbarNav">

<ul class="navbar-nav me-auto">

<li class="nav-item">
<a class="nav-link" href="index.jsp">Home</a>
</li>

<li class="nav-item">
<a class="nav-link" href="ProductServlet">Products</a>
</li>

<li class="nav-item">
<a class="nav-link" href="CartServlet">Cart</a>
</li>

<li class="nav-item">
<a class="nav-link" href="OrderHistoryServlet">Orders</a>
</li>



</ul>

<ul class="navbar-nav">

<li class="nav-item">
<a class="nav-link text-warning" href="logout">Logout</a>
</li>

</ul>

</div>

</div>

</nav>