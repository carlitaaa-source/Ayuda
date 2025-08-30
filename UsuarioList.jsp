
<%@page import="java.util.List"%>
<%@page import="modelo.Usuario"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Usuarios - Cine Camaleon</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
body { background-color: #1c1c1c; color: #f5f5f5; }
.table { color: #f5f5f5; }
.table th { background-color: #333; }
.table td { background-color: #222; }
.btn { margin: 2px; }
</style>
</head>
<body>
<%@ include file="../menu.jsp" %>

<div class="container mt-4">
  <div class="d-flex justify-content-between mb-3">
    <h3>Listado de Usuarios</h3>
    <a href="usuarioNuevo.jsp" class="btn btn-primary">Nuevo Usuario</a>
  </div>

  <table class="table table-bordered">
    <thead>
      <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Apellido</th>
        <th>Email</th>
        <th>Rol</th>
        <th>Acciones</th>
      </tr>
    </thead>
    <tbody>
      <%
        List<Usuario> listaUsuarios = (List<Usuario>) request.getAttribute("dataUsuario");
        if (listaUsuarios != null) {
            for (Usuario u : listaUsuarios) {
      %>
      <tr>
        <td><%=u.getUsuario_id()%></td>
        <td><%=u.getNombre()%></td>
        <td><%=u.getApellido()%></td>
        <td><%=u.getEmail()%></td>
        <td><%=u.getRol()%></td>
        <td>
          <a href="ServletUsuario?type=info&id=<%=u.getUsuario_id()%>" class="btn btn-warning btn-sm">Ver</a>
          <a href="ServletUsuario?type=editar&id=<%=u.getUsuario_id()%>" class="btn btn-success btn-sm">Editar</a>
          <a href="ServletUsuario?type=eliminar&id=<%=u.getUsuario_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
        </td>
      </tr>
      <% } } %>
    </tbody>
  </table>
</div>
</body>
</html>
