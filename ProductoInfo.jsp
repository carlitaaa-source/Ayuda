<%@page import="modelo.Producto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
Producto producto = (Producto) request.getAttribute("dataProducto");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalle del Producto</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<style>
body { background-color: #121212; color: #fff; }
label { color: #fff; }
input[disabled] { background-color: #2a2a2a; color: #fff; }
</style>
</head>
<body>
<%@include file="menu.jsp"%>
<div class="container mt-4">
  <h3>Detalle del Producto</h3>
  <form>
    <div class="mb-3">
      <label>ID Producto</label>
      <input type="text" class="form-control" value="<%= (producto != null) ? producto.getProducto_id() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Nombre Producto</label>
      <input type="text" class="form-control" value="<%= (producto != null) ? producto.getNombre_producto() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Tipo Producto</label>
      <input type="number" class="form-control" value="<%= (producto != null) ? producto.getTipo_producto_id() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Descripción</label>
      <input type="text" class="form-control" value="<%= (producto != null) ? producto.getDescripcion() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Precio</label>
      <input type="number" class="form-control" value="<%= (producto != null) ? producto.getPrecio_producto() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Stock</label>
      <input type="number" class="form-control" value="<%= (producto != null) ? producto.getStock() : "" %>" disabled>
    </div>
    <a href="ServletProducto?type=listar" class="btn btn-secondary">Regresar</a>
  </form>
</div>
</body>
</html>
