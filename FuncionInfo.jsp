<%@page import="modelo.Funcion"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
Funcion funcion = (Funcion) request.getAttribute("dataFuncion");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalle de Función</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<style>
body { background-color: #121212; color: #fff; }
label { color: #fff; }
input[disabled] { background-color: #2a2a2a; color: #fff; }
</style>
</head>
<body>
<%@include file="../menu.jsp"%>
<div class="container mt-4">
  <h3>Detalle de Función</h3>
  <form>
    <div class="mb-3">
      <label>ID Función</label>
      <input type="text" class="form-control" value="<%= (funcion != null) ? funcion.getFuncion_id() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Pelicula ID</label>
      <input type="text" class="form-control" value="<%= (funcion != null) ? funcion.getPelicula_id() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Sala ID</label>
      <input type="text" class="form-control" value="<%= (funcion != null) ? funcion.getSala_id() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Fecha y Hora</label>
      <input type="text" class="form-control" value="<%= (funcion != null && funcion.getFecha_hora() != null) ? funcion.getFecha_hora() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Asientos Disponibles</label>
      <input type="number" class="form-control" value="<%= (funcion != null) ? funcion.getAsientos_disponibles() : "" %>" disabled>
    </div>
    <a href="ServletFuncion?type=listar" class="btn btn-secondary">Regresar</a>
  </form>
</div>
</body>
</html>
