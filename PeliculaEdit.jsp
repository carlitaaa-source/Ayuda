<%@page import="modelo.Pelicula"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
Pelicula pelicula = (Pelicula) request.getAttribute("peliculaDataEdit");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Editar Película</title>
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
  <h3>Editar Película</h3>
  <form action="ServletPelicula" method="post">
    <input type="hidden" name="type" value="editar">
    <input type="hidden" name="pelicula_id" value="<%= (pelicula != null) ? pelicula.getPelicula_id() : "" %>">

    <div class="mb-3">
      <label>Título</label>
      <input type="text" name="titulo" class="form-control" value="<%= (pelicula != null) ? pelicula.getTitulo() : "" %>" required>
    </div>
    <div class="mb-3">
      <label>Clasificación ID</label>
      <input type="number" name="clasificacion_id" class="form-control" value="<%= (pelicula != null) ? pelicula.getClasificacion_id() : "" %>" required>
    </div>
    <div class="mb-3">
      <label>Género ID</label>
      <input type="number" name="genero_id" class="form-control" value="<%= (pelicula != null) ? pelicula.getGenero_id() : "" %>" required>
    </div>
    <div class="mb-3">
      <label>Duración</label>
      <input type="text" name="duracion" class="form-control" value="<%= (pelicula != null) ? pelicula.getDuracion() : "" %>" required>
    </div>
    <div class="mb-3">
      <label>Idioma</label>
      <input type="text" name="idioma" class="form-control" value="<%= (pelicula != null) ? pelicula.getIdioma() : "" %>" required>
    </div>

    <button type="submit" class="btn btn-warning">Actualizar Película</button>
    <a href="ServletPelicula?type=listar" class="btn btn-secondary">C
