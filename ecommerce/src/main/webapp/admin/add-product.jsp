<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="../AddProductServlet" method="post">

Product Name:<br>
<input type="text" name="name"><br><br>

Description:<br>
<input type="text" name="description"><br><br>

Price:<br>
<input type="text" name="price"><br><br>

Stock:<br>
<input type="text" name="stock"><br><br>

Image Name:<br>
<input type="text" name="image"><br><br>

Category ID:<br>
<input type="text" name="categoryId"><br><br>

<input type="submit" value="Add Product">

</form>
</body>
</html>