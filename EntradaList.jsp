<%@page import="java.util.List"%>
<%@page import="modelo.Entrada"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%><!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Entradas</title>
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
  <h3>Listado de Entradas</h3>
  <a href="ServletEntrada?type=nuevo" class="btn btn-success mb-2">Nueva Entrada</a>
  <table class="table table-dark table-striped">
    <thead>
      <tr>
        <th>ID</th>
        <th>Usuario</th>
        <th>Función</th>
        <th>Precio</th>
        <th>Acciones</th>
      </tr>
    </thead>
    <tbody>
      <%
      List<Entrada> listaEntradas = (List<Entrada>) request.getAttribute("dataEntrada");
      if(listaEntradas != null){
        for(Entrada e : listaEntradas){
      %>
      <tr>
        <td><%= e.getEntrada_id() %></td>
        <td><%= e.getUsuario_id() %></td>
        <td><%= e.getFuncion_id() %></td>
        <td><%= e.getPrecio_entrada() %></td>
        <td>
          <a href="ServletEntrada?type=info&id=<%=e.getEntrada_id()%>" class="btn btn-primary btn-sm">Ver</a>
          <a href="ServletEntrada?type=editar&id=<%=e.getEntrada_id()%>" class="btn btn-warning btn-sm">Editar</a>
          <a href="ServletEntrada?type=eliminar&id=<%=e.getEntrada_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
        </td>
      </tr>
      <% } } %>
    </tbody>
  </table>
</div>
</body>
</html>
