<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
<head>
<meta charset="UTF-8">
<title>Nueva Entrada</title>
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
  <h3>Registrar Nueva Entrada</h3>
  <form action="ServletEntrada" method="post">
    <input type="hidden" name="type" value="nuevo">
    <div class="mb-3">
      <label>ID Entrada</label>
      <input type="text" name="entrada_id" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>ID Usuario</label>
      <input type="text" name="usuario_id" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>ID Función</label>
      <input type="text" name="funcion_id" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Precio</label>
      <input type="text" name="precio_entrada" class="form-control" required>
    </div>
    <button type="submit" class="btn btn-success">Guardar Entrada</button>
    <a href="ServletEntrada?type=listar" class="btn btn-secondary">Cancelar</a>
  </form>
</div>
</body>
</html>
