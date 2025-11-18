<%@ page language="java"%>
<%
    // Validar si hay sesión
    HttpSession sesion = request.getSession(false);
    if (sesion == null || sesion.getAttribute("usuario") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String nombre = (String) sesion.getAttribute("nombre");
    String contenido = request.getAttribute("contenido") == null 
                        ? "inicio.jsp" 
                        : (String) request.getAttribute("contenido");
    String rol = (String) sesion.getAttribute("rol");
    String idUsuario = (String) sesion.getAttribute("idUsuario");
%>



<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">
    <title>Inicio - Inventario</title>

    <!-- Bootstrap -->
    <link rel="stylesheet"  href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    
</head>
<body class="bg-light">

    <nav class="navbar navbar-expand-lg bg-primary navbar-dark">
	  <div class="container-fluid">
	    <a class="navbar-brand text-white" href="home.jsp?view=inicio" >
		  Sistema de Inventario
		</a>
	    <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
	            data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent"
	            aria-expanded="false" aria-label="Toggle navigation">
	      <span class="navbar-toggler-icon"></span>
	    </button>
	    <div class="collapse navbar-collapse" id="navbarSupportedContent">
	      <ul class="navbar-nav mb-2 mb-lg-0">
	        <li class="nav-item">
	          <a class="nav-link text-white" href="${pageContext.request.contextPath}/productos">Inventario</a>
	        </li>
	        <% if (rol != null && rol.equals("2")) { %>
				<li class="nav-item">
		          <a class="nav-link text-white" href="${pageContext.request.contextPath}/salidas">Salidas de productos</a>
		        </li>
			<% } %>
			<% if (rol != null && rol.equals("1")) { %>
		        <li class="nav-item">
		          <a class="nav-link text-white" href="${pageContext.request.contextPath}/historial">Historial</a>
		        </li>
		    <% } %>
	      </ul>
	      <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
	        <li class="nav-item">
	          <span class="nav-link text-white">
	          	<i class="bi bi-person-circle me-1"></i><%= nombre %>
	          </span>
	        </li>
	        <li class="nav-item">
			  <a href="logout" class="nav-link text-white" title="Cerrar sesión">
			    <i class="bi bi-box-arrow-right"></i>
			  </a>
			</li>
	      </ul>
	    </div>
	  </div>
	</nav>
	<div class="container mt-4">
        <jsp:include page="<%= contenido %>" />
    </div>
</body>
</html>
