<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Nueva Película</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<style>
body { background-color: #121212; color: #fff; }
label { color: #fff; }
</style>
</head>
<body>
<%@include file="menu.jsp"%>
<div class="container mt-4">
  <h3>Nueva Película</h3>
  <form action="ServletPelicula" method="post">
    <input type="hidden" name="type" value="nuevo">
    <div class="mb-3">
      <label>Título</label>
      <input type="text" name="titulo" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Clasificación ID</label>
      <input type="number" name="clasificacion_id" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Género ID</label>
      <input type="number" name="genero_id" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Duración</label>
      <input type="text" name="duracion" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Idioma</label>
      <input type="text" name="idioma" class="form-control" required>
    </div>
    <button type="submit" class="btn btn-primary">Guardar Película</button>
    <a href="ServletPelicula?type=listar" class="btn btn-secondary">Cancelar</a>
  </form>
</div>
</body>
</html>
