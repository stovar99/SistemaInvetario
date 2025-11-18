<%@page import="java.util.*, com.model.Movimiento"%>

<h3>Historial de Movimientos</h3>

<form method="get" action="historial" class="mb-3">
    <label>Filtrar por tipo:</label>
    <select name="tipo" class="form-select" onchange="this.form.submit()">
	    <option value="0"  ${tipo == "0" ? "selected" : ""}>Todos</option>
	    <option value="1"  ${tipo == "1" ? "selected" : ""}>Entradas</option>
	    <option value="2"  ${tipo == "2" ? "selected" : ""}>Salidas</option>
	</select>
</form>

<table class="table table-bordered">
    <tr class="table-primary">
        <th>Producto</th>
        <th>Tipo</th>
        <th>Usuario</th>
        <th>Fecha</th>
    </tr>

    <% List<Movimiento> lista = (List<Movimiento>) request.getAttribute("lista");
       for (Movimiento m : lista) { %>

        <tr>
            <td><%= m.getProducto() %></td>
            <td><%= m.getTipo() == 1 ? "Entrada" : "Salida" %></td>
            <td><%= m.getUsuario() %></td>
            <td><%= m.getFecha() %></td>
        </tr>

    <% } %>

</table>

