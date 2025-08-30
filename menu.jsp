<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cine - Menú</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        body { background-color: #121212; color: #fff; font-family: 'Segoe UI', sans-serif; }
        .navbar { background-color: #1F1F1F; }
        .navbar-brand, .nav-link { color: #FFD700 !important; }
        .dropdown-menu { background-color: #1F1F1F; }
        .dropdown-item { color: #fff !important; }
    </style>
</head>
<body>
<%
    HttpSession sesion = request.getSession();
    if(sesion.getAttribute("usuario") == null){
        response.sendRedirect("login.jsp");
    }
%>

<nav class="navbar navbar-expand-lg navbar-dark">
  <div class="container-fluid">
    <a class="navbar-brand" href="home.jsp">Cine Camaleon</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarNav">
      <ul class="navbar-nav">
        
        <li class="nav-item">
          <a class="nav-link" href="home.jsp">Inicio</a>
        </li>
        
        <li class="nav-item dropdown">
          <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">Usuarios</a>
          <ul class="dropdown-menu">
            <li><a class="dropdown-item" href="ServletUsuario?type=listar">Listar Usuarios</a></li>
            <li><a class="dropdown-item" href="ServletUsuario?type=logout">Cerrar Sesión</a></li>
          </ul>
        </li>

        <li class="nav-item dropdown">
          <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">Gestiones</a>
          <ul class="dropdown-menu">
            <li><a class="dropdown-item" href="ServletProducto?type=listar">Productos</a></li>
            <li><a class="dropdown-item" href="ServletEntrada?type=listar">Entradas</a></li>
          </ul>
        </li>

      </ul>
    </div>
  </div>
</nav>
<br>
</body>
</html>
