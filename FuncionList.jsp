<%@page import="java.util.List"%>
<%@page import="modelo.Funcion"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Funciones</title>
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
  <h3>Listado de Funciones</h3>
  <a href="ServletFuncion?type=nuevo" class="btn btn-primary mb-2">Nueva Función</a>
  <table class="table table-dark table-striped">
    <thead>
      <tr>
        <th>ID</th>
        <th>Pelicula</th>
        <th>Sala</th>
        <th>Fecha y Hora</th>
        <th>Asientos</th>
        <th>Acciones</th>
      </tr>
    </thead>
    <tbody>
      <%
      List<Funcion> listaFunciones = (List<Funcion>) request.getAttribute("dataFuncion");
      if (listaFunciones != null) {
          for (Funcion f : listaFunciones) {
      %>
      <tr>
        <td><%= f.getFuncion_id() %></td>
        <td><%= f.getTituloPelicula() %></td>
        <td><%= f.getSala_id() %></td>
        <td><%= f.getFecha_hora() %></td>
        <td><%= f.getAsientos_disponibles() %></td>
        <td>
          <a href="ServletFuncion?type=info&id=<%=f.getFuncion_id()%>" class="btn btn-warning btn-sm">Ver</a>
          <a href="ServletFuncion?type=infoEdit&id=<%=f.getFuncion_id()%>" class="btn btn-warning btn-sm">Editar</a>
          <a href="ServletFuncion?type=eliminar&id=<%=f.getFuncion_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
        </td>
      </tr>
      <%
          }
      }
      %>
    </tbody>
  </table>
</div>
</body>
</html>
