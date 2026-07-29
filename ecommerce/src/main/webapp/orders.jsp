<%@ page import="java.util.*,com.model.Order" %>

<!DOCTYPE html>
<html>
<head>
<title>My Orders</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f5f7fa;
}

.order-card{
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0 4px 15px rgba(0,0,0,0.1);
}
</style>

</head>

<body>
<jsp:include page="navbar.jsp" />
<div class="container mt-5">

<div class="order-card">

<h2 class="text-center mb-4">Order History</h2>

<table class="table table-bordered table-hover text-center align-middle">

<thead class="table-dark">
<tr>
<th>Order ID</th>
<th>Total Amount</th>
<th>Order Date</th>
<th>Status</th>
</tr>
</thead>

<tbody>

<%
List<Order> orders = (List<Order>)request.getAttribute("orders");

for(Order o : orders){
%>

<tr>

<td><%=o.getOrderId()%></td>

<td>₹<%=o.getTotalAmount()%></td>

<td><%=o.getOrderDate()%></td>

<td>
<span class="badge bg-success">
<%=o.getStatus()%>
</span>
</td>

</tr>

<%
}
%>

</tbody>

</table>

</div>

</div>

</body>
</html>