<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.model.Producto" %>
<%@ page import="java.util.List" %>
<%
String rol = (String) session.getAttribute("rol");
%>

<h2>Inventario de Productos</h2>
<% if (rol != null && rol.equals("1")) { %>
	<button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#productoModal"> Agregar Producto</button>
<% } %>
<hr>
<table class="table table-bordered">
    <tr class="table-primary">
        <th>ID</th>
        <th>Nombre</th>
        <th>Cantidad</th>
        <th>Estatus</th>
        <% if (rol != null && rol.equals("1")) { %>
        	<th>Acciones</th>
        <% } %>
    </tr>

    <% 
        List<Producto> lista = (List<Producto>) request.getAttribute("lista");
        if (lista != null) {
            for (Producto p : lista) { 
            	if ("2".equals(rol) && !p.isEstatus()) {
                    continue; // saltar productos inactivos
                }
    %>

    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getNombre() %></td>
        <td><%= p.getCantidad() %></td>
        <td><%= p.isEstatus() ? "Activo" : "Inactivo" %></td>

		<% if (rol != null && rol.equals("1")) { %>
			<td>
	            <% if (p.isEstatus()) { %>
	            <form method="post" action="productos" style="display:inline;">
	                <input type="hidden" name="accion" value="aumentar">
	                <input type="hidden" name="id" value="<%= p.getId() %>">
	                <input type="number" name="cantidad" min="1" required>
	                <button class="btn btn-primary btn-sm">Añadir</button>
	            </form>
	            <% } %>
	
	            <form method="post" action="productos" style="display:inline;">
	                <input type="hidden" name="accion" value="estatus">
	                <input type="hidden" name="id" value="<%= p.getId() %>">
	                <input type="hidden" name="activo" value="<%= !p.isEstatus() %>">
	                <button class="btn <%= p.isEstatus() ? "btn-danger" : "btn-success" %> btn-sm">
	                    <%= p.isEstatus() ? "Desactivar" : "Activar" %>
	                </button>
	            </form>
	        </td>
   

		<% } %>
        
    </tr>
    <%  
            }
        }
    %>
</table>

<div class="modal fade" id="productoModal" tabindex="-1" aria-labelledby="productoModalLabel" aria-hidden="true">>
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header bg-primary text-white">
        <h5 class="modal-title">Producto</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body">
		<form action="productos" method="post">
		    <input type="hidden" name="accion" value="agregar">
		
		    <div class="mb-3">
		        <label>Nombre</label>:
		        <input type="text" name="nombre" class="form-control">
		    </div>
		
		    <div class="mb-3">
		        <label>Descripción</label>:
		        <input type="text" name="descripcion" class="form-control">
		    </div>
			
			<div class="mb-3 text-center">
		    	<button class="btn btn-primary">Agregar</button>
		    	<button class="btn btn-warning" type="reset">Limpiar</button>
		    </div>
		</form>
      </div>
      <div class="modal-footer">
        <button type="button" class="btn btn-danger" data-bs-dismiss="modal">Cerrar</button>
      </div>
    </div>
  </div>
</div>



