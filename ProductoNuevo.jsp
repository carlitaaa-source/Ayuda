<%@page import="modelo.Producto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Nuevo Producto</title>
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
  <h3>Registrar Nuevo Producto</h3>
  <form action="ServletProducto" method="post">
    <input type="hidden" name="type" value="nuevo">
    <div class="mb-3">
      <label>ID Producto</label>
      <input type="text" name="producto_id" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Nombre Producto</label>
      <input type="text" name="nombre_producto" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Tipo Producto</label>
      <input type="number" name="tipo_producto_id" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Descripción</label>
      <input type="text" name="descripcion" class="form-control">
    </div>
    <div class="mb-3">
      <label>Precio</label>
      <input type="number" step="0.01" name="precio_producto" class="form-control" required>
    </div>
    <div class="mb-3">
      <label>Stock</label>
      <input type="number" name="stock" class="form-control" required>
    </div>
    <button type="submit" class="btn btn-success">Guardar Producto</button>
    <a href="ServletProducto?type=listar" class="btn btn-secondary">Cancelar</a>
  </form>
</div>
</body>
</html>
