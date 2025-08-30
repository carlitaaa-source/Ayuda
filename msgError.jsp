<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error - MiCine</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<style>
body { background-color: #111; color: #f5f5f5; }
</style>
</head>
<body>
<div class="container mt-5 text-center">
    <h3>Ha ocurrido un error: ${sessionScope.mensaje}</h3>
    <a href="home.jsp" class="btn btn-primary mt-3">Regresar al inicio</a>
</div>
</body>
</html>
