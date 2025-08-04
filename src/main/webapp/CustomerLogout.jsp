<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Customer Logout</title>
</head>
<body>
    <h3 style="color:green;">
        <%= request.getAttribute("msg") %>
    </h3>
    <a href="CustomerLogin.html">Customer Login</a> |
    <a href="AdminLogin.html">AdminLogin</a>
</body>
</html>
