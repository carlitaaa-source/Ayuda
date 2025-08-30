<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Inicio - MiCine</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<style>
body { background-color: #111; color: #f5f5f5; }
</style>
</head>
<body>
<%@ include file="menu.jsp" %>

<div class="container mt-5">
  <div class="text-center">
    <h2>Bienvenido, <%= session.getAttribute("usuario") %>!</h2>
    <p>Gestiona tu cine de manera sencilla y rápida.</p>
  </div>
</div>

</body>
</html>
