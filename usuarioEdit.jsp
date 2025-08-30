<%@page import="modelo.Usuario"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
  Usuario usuario = (Usuario) request.getAttribute("usuarioDataEdit");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Editar Usuario - Cine Camaleon</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
body { background-color: #1c1c1c; color: #f5f5f5; }
.card { background-color: #222; color: #f5f5f5; }
</style>
</head>
<body>
<%@ include file="../menu.jsp" %>

<div class="container mt-4">
  <div class="card p-4">
    <h3>Editar Usuario</h3>
    <form action="ServletUsuario" method="post">
      <input type="hidden" name="type" value="editar">
      <input type="hidden" name="idUsuario" value="<%= usuario != null ? usuario.getUsuario_id() : "" %>">
      
      <div class="mb-3">
        <label>Nombre</label>
        <input type="text" class="form-control" name="txtNombre" value="<%= usuario != null ? usuario.getNombre() : "" %>">
      </div>
      <div class="mb-3">
        <label>Apellido</label>
        <input type="text" class="form-control" name="txtApellido" value="<%= usuario != null ? usuario.getApellido() : "" %>">
      </div>
      <div class="mb-3">
        <label>Email</label>
        <input type="email" class="form-control" name="txtEmail" value="<%= usuario != null ? usuario.getEmail() : "" %>">
      </div>
      <div class="mb-3">
        <label>Rol</label>
        <select name="cboRol" class="form-control">
          <option value="admin" <%= usuario != null && "admin".equals(usuario.getRol()) ? "selected" : "" %>>Admin</option>
          <option value="usuario" <%= usuario != null && "usuario".equals(usuario.getRol()) ? "selected" : "" %>>Usuario</option>
        </select>
      </div>
      <button type="submit" class="btn btn-primary">Actualizar Usuario</button>
      <a href="usuarioList.jsp" class="btn btn-secondary">Cancelar</a>
    </form>
  </div>
</div>
</body>
</html>
