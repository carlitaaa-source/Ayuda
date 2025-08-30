<%@page import="java.util.List"%>
<%@page import="modelo.Pelicula"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Películas</title>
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
  <h3>Listado de Películas</h3>
  <a href="ServletPelicula?type=nuevo" class="btn btn-primary mb-2">Nueva Película</a>
  <table class="table table-dark table-striped">
    <thead>
      <tr>
        <th>ID</th>
        <th>Título</th>
        <th>Clasificación</th>
        <th>Género</th>
        <th>Duración</th>
        <th>Idioma</th>
        <th>Acciones</th>
      </tr>
    </thead>
    <tbody>
      <%
      List<Pelicula> listaPeliculas = (List<Pelicula>) request.getAttribute("dataPelicula");
      if (listaPeliculas != null) {
          for (Pelicula p : listaPeliculas) {
      %>
      <tr>
        <td><%= p.getPelicula_id() %></td>
        <td><%= p.getTitulo() %></td>
        <td><%= p.getClasificacion() %></td>
        <td><%= p.getGenero() %></td>
        <td><%= p.getDuracion() %></td>
        <td><%= p.getIdioma() %></td>
        <td>
          <a href="ServletPelicula?type=info&id=<%=p.getPelicula_id()%>" class="btn btn-warning btn-sm">Ver</a>
          <a href="ServletPelicula?type=infoEdit&id=<%=p.getPelicula_id()%>" class="btn btn-warning btn-sm">Editar</a>
          <a href="ServletPelicula?type=eliminar&id=<%=p.getPelicula_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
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
