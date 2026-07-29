<%@ page import="java.util.*,com.model.Cart" %>

<!DOCTYPE html>
<html>
<head>
<title>My Cart</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f5f7fa;
}

.cart-card{
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0 4px 15px rgba(0,0,0,0.1);
}

.product-img{
    width:80px;
    height:80px;
    object-fit:cover;
}
</style>

</head>

<body>
<jsp:include page="navbar.jsp" />
<div class="container mt-5">

<div class="cart-card">

<h2 class="text-center mb-4">Shopping Cart</h2>

<table class="table table-bordered table-hover text-center align-middle">

<tr class="table-dark">
<th>Image</th>
<th>Product</th>
<th>Price</th>
<th>Quantity</th>
<th>Total</th>
<th>Remove</th>
</tr>

<%
List<Cart> cartList = (List<Cart>)request.getAttribute("cartList");

double grandTotal = 0;

for(Cart c : cartList){

double total = c.getPrice() * c.getQuantity();
grandTotal += total;
%>

<tr>

<td>
<img src="images/<%=c.getImage()%>" class="product-img">
</td>

<td><%=c.getProductName()%></td>

<td>₹<%=c.getPrice()%></td>

<td><%=c.getQuantity()%></td>

<td>₹<%=total%></td>

<td>
<a href="RemoveFromCartServlet?cartId=<%=c.getCartId()%>" class="btn btn-danger btn-sm">
Remove
</a>
</td>

</tr>

<%
}
%>

</table>

<div class="text-end mt-3">
<h4>Grand Total: ₹<%=grandTotal%></h4>
</div>

<div class="text-end mt-3">

<form action="PlaceOrderServlet" method="post">
<button type="submit" class="btn btn-success">
Place Order
</button>
</form>

</div>

</div>

</div>

</body>
</html>