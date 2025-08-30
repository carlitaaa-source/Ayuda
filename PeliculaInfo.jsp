<%@page import="modelo.Pelicula"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
Pelicula pelicula = (Pelicula) request.getAttribute("dataPelicula");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalle de Película</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<style>
body { background-color: #121212; color: #fff; }
label { color: #fff; }
input[disabled] { background-color: #2a2a2a; color: #fff; }
</style>
</head>
<body>
<%@include file="../menu.jsp"%>
<div class="container mt-4">
  <h3>Detalle de Película</h3>
  <form>
    <div class="mb-3">
      <label>ID Película</label>
      <input type="text" class="form-control" value="<%= (pelicula != null) ? pelicula.getPelicula_id() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Título</label>
      <input type="text" class="form-control" value="<%= (pelicula != null) ? pelicula.getTitulo() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Clasificación</label>
      <input type="text" class="form-control" value="<%= (pelicula != null) ? pelicula.getClasificacion() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Género</label>
      <input type="text" class="form-control" value="<%= (pelicula != null) ? pelicula.getGenero() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Duración</label>
      <input type="text" class="form-control" value="<%= (pelicula != null) ? pelicula.getDuracion() : "" %>" disabled>
    </div>
    <div class="mb-3">
      <label>Idioma</label>
      <input type="text" class="form-control" value="<%= (pelicula != null) ? pelicula.getIdioma() : "" %>" disabled>
    </div>
    <a href="ServletPelicula?type=listar" class="btn btn-secondary">Regresar</a>
  </form>
</div>
</body>
</html>
