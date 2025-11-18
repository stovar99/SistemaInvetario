<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <title>Login - Sistema de Inventario</title>

    <!-- Bootstrap 5 CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: #f1f3f6;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .login-card {
            width: 380px;
            border-radius: 15px;
            padding: 30px;
            background: #ffffff;
            box-shadow: 0px 0px 15px rgba(0, 0, 0, 0.15);
        }

        .title {
            font-weight: bold;
            margin-bottom: 20px;
            text-align: center;
            color: #333;
        }
    </style>
</head>

<body>

<div class="login-card">

    <h3 class="title">Inicio de Sesión</h3>

    <!-- MENSAJE DE ERROR -->
    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <div class="alert alert-danger text-center">
            <%= error %>
        </div>
    <% } %>

    <form method="post" action="${pageContext.request.contextPath}/login">
        <div class="mb-3">
            <label class="form-label">Usuario</label>:
            <input type="text" name="username" class="form-control" placeholder="Ingrese su usuario" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Contraseña</label>:
            <input type="password" name="password" class="form-control" placeholder="Ingrese su contraseña" required>
        </div>

        <button class="btn btn-primary w-100" type="submit">Ingresar</button>
    </form>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
