<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<h2>Salida de Productos</h2>
<table class="table table-bordered">
    <thead class="table-primary">
        <tr>
            <th>Producto</th>
            <th>Cantidad disponible</th>
            <th>Salida</th>
        </tr>
    </thead>
    <tbody>
    <c:forEach var="p" items="${lista}">
    	<tr class="text-center">
        	<td>${p.nombre}</td>
            <td>${p.cantidad}</td>
            <td>
              <form action="salidas" method="post">
                   <input type="hidden" name="id" value="${p.id}">
                   <input type="number"  name="cantidad"  min="1" 
                      max="${p.cantidad}"  required aria-label="Cantidad a sacar para ${p.nombre}" 
                      title="Ingrese una cantidad entre 1 y ${p.cantidad}">
                 
                        <button type="submit" class="btn btn-primary"
                                ${p.cantidad == 0 ? 'disabled' : ''}>
                            Registrar
                        </button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>
