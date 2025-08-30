<%@page import="modelo.Funcion"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
Funcion funcion = (Funcion) request.getAttribute("funcionDataEdit");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Editar Función</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<style>
body { background-color: #121212; color: #fff; }
label { color: #fff; }
</style>
</head>
<body>
<%@include file="../menu.jsp"%>
<div class="container mt-4">
  <h3>Editar Función</h3>
  <form action="ServletFuncion" method="post">
    <input type="hidden" name="type" value="editar">
    <input type="hidden" name="funcion_id" value="<%= (funcion != null) ? funcion.getFuncion_id() : "" %>">

    <div class="mb-3">
      <label>Pelicula ID</label>
      <input type="text" name="pelicula_id" class="form-control" value="<%= (funcion != null) ? funcion.getPelicula_id() : "" %>" required>
    </div>
    <div class="mb-3">
      <label>Sala ID</label>
      <input type="text" name="sala_id" class="form-control" value="<%= (funcion != null) ? funcion.getSala_id() : "" %>" required>
    </div>
    <div class="mb-3">
      <label>Fecha y Hora</label>
      <input type="datetime-local" name="fecha_hora" class="form-control" value="<%= (funcion != null && funcion.getFecha_hora() != null) ? funcion.getFecha_hora().toInstant().toString().substring(0,16) : "" %>" required>
    </div>
    <div class="mb-3">
      <label>Asientos Disponibles</label>
      <input type="number" name="asientos_disponibles" class="form-control" value="<%= (funcion != null) ? funcion.getAsientos_disponibles() : "" %>" required>
    </div>

    <button type="submit" class="btn btn-warning">Actualizar Función</button>
    <a href="ServletFuncion?type=listar" class="btn btn-secondary">Cancelar</a>
  </form>
</div>
</body>
</html>
