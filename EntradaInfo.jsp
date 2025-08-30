<%@page import="modelo.Entrada"%>
<%
Entrada e = (Entrada) request.getAttribute("dataEntrada");
%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%><!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalle Entrada</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<style>
body { background-color: #121212; color: #fff; }
label { color: #fff; }
input[disabled] { background-color: #212121; color: #fff; }
</style>
</head>
<body>
<%@include file="menu.jsp"%>
<div class="container mt-4">
  <h3>Detalle de Entrada</h3>
  <form>
    <div class="mb-3">
      <label>ID Entrada</label>
      <input type="text" class="form-control" value="<%= e.getEntrada_id() %>" disabled>
    </div>
    <div class="mb-3">
      <label>ID Usuario</label>
      <input type="text" class="form-control" value="<%= e.getUsuario_id() %>" disabled>
    </div>
    <div class="mb-3">
      <label>ID Función</label>
      <input type="text" class="form-control" value="<%= e.getFuncion_id() %>" disabled>
    </div>
    <div class="mb-3">
      <label>Precio</label>
      <input type="text" class="form-control" value="<%= e.getPrecio_entrada() %>" disabled>
    </div>
    <a href="ServletEntrada?type=listar" class="btn btn-secondary">Regresar</a>
  </form>
</div>
</body>
</html>
