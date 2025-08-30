<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container d-flex justify-content-center align-items-center vh-100">
    <div class="card shadow p-4" style="width: 350px; border-radius: 15px;">
        <h3 class="text-center mb-4">Iniciar Sesión</h3>

        <form action="UsuarioServlet" method="post">
    <input type="hidden" name="action" value="login">

    <div class="mb-3">
        <label>Correo</label>
        <input type="text" class="form-control" name="email" required>
    </div>

    <div class="mb-3">
        <label>Contraseña</label>
        <input type="password" class="form-control" name="clave" required>
    </div>

    <button type="submit" class="btn btn-primary w-100">Ingresar</button>
</form>

        <%
            String error = request.getParameter("error");
            if (error != null) {
        %>
        <div class="alert alert-danger mt-3 text-center">
            Usuario o contraseña incorrectos.
        </div>
        <% } %>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
