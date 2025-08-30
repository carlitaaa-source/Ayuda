<%@page import="java.util.List"%>
<%@page import="modelo.Producto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Productos</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<style>
body { background-color: #121212; color: #fff; }
table { color: #fff; }
</style>
</head>
<body>
<%@include file="../menu.jsp"%>
<div class="container mt-4">
  <h3>Listado de Productos</h3>
  <a href="ServletProducto?type=nuevo" class="btn btn-success mb-2">Nuevo Producto</a>
  <table class="table table-dark table-striped">
    <thead>
      <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Tipo</th>
        <th>Descripción</th>
        <th>Precio</th>
        <th>Stock</th>
        <th>Acciones</th>
      </tr>
    </thead>
    <tbody>
      <%
      List<Producto> listaProductos = (List<Producto>) request.getAttribute("dataProducto");
      if(listaProductos != null){
        for(Producto p : listaProductos){
      %>
      <tr>
        <td><%= p.getProducto_id() %></td>
        <td><%= p.getNombre_producto() %></td>
        <td><%= p.getTipo_producto_id() %></td>
        <td><%= p.getDescripcion() %></td>
        <td><%= p.getPrecio_producto() %></td>
        <td><%= p.getStock() %></td>
        <td>
          <a href="ServletProducto?type=info&id=<%=p.getProducto_id()%>" class="btn btn-primary btn-sm">Ver</a>
          <a href="ServletProducto?type=editar&id=<%=p.getProducto_id()%>" class="btn btn-warning btn-sm">Editar</a>
          <a href="ServletProducto?type=eliminar&id=<%=p.getProducto_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
        </td>
      </tr>
      <% } } %>
    </tbody>
  </table>
</div>
</body>
</html>
