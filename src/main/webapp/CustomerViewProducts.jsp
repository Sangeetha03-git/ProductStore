<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.*, test.ProductBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>CustomerProductView</title>
</head>
<body>
<h2>Available Products</h2>
<table border="1" cellpadding="10">
        <tr style="background-color: lightblue;">
            <th>Code</th>
            <th>Name</th>
            <th>Price</th>
            <th>Quantity</th>
        </tr>

        <%
            ArrayList<ProductBean> alist = (ArrayList<ProductBean>) session.getAttribute("alist");
            if (alist != null && !alist.isEmpty()) {
                for (ProductBean p : alist) {
        %>
        <tr>
            <td><%= p.getCode() %></td>
            <td><%= p.getName() %></td>
            <td><%= p.getPrice() %></td>
            <td><%= p.getQty() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="4" style="color:red;">No products available</td>
        </tr>
        <%
            }
        %>
    </table>
    <br>
    <a href="CustomerHome.jsp">Back to Home</a>
</body>
</html>