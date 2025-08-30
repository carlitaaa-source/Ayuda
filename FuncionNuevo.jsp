<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Nuevo Función</title>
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
  <h3>Nueva Función</h3>
  <form action="ServletFuncion" method="post">
    <input type="hidden" name="type" value="nuevo">
    <div class="mb-3">
      <label>Pelicula ID</label>
      <input type="text" name="pelicula_id" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Sala ID</label>
      <input type="text" name="sala_id" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Fecha y Hora</label>
      <input type="datetime-local" name="fecha_hora" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Asientos Disponibles</label>
      <input type="number" name="asientos_disponibles" class="form-control" required>
    </div>
    <button type="submit" class="btn btn-primary">Guardar Función</button>
    <a href="ServletFuncion?type=listar" class="btn btn-secondary">Cancelar</a>
  </form>
</div>
</body>
</html>
