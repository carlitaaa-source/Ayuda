<%@page import="modelo.Usuario"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
  Usuario usuario = (Usuario) request.getAttribute("usuarioData");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Informacion Usuario - Cine Camaleon</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
body { background-color: #1c1c1c; color: #f5f5f5; }
.card { background-color: #222; color: #f5f5f5; }
</style>
</head>
<body>
<%@ include file="../menu.jsp" %>

<div class="container mt-4">
  <div class="card p-4">
    <h3>Detalle del Usuario</h3>
    <div class="mb-3"><strong>Nombre:</strong> <%= usuario != null ? usuario.getNombre() : "" %></div>
    <div class="mb-3"><strong>Apellido:</strong> <%= usuario != null ? usuario.getApellido() : "" %></div>
    <div class="mb-3"><strong>Email:</strong> <%= usuario != null ? usuario.getEmail() : "" %></div>
    <div class="mb-3"><strong>Rol:</strong> <%= usuario != null ? usuario.getRol() : "" %></div>
    <a href="usuarioList.jsp" class="btn btn-secondary">Regresar</a>
  </div>
</div>
</body>
</html>
