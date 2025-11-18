package com.controller;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.MovimientoDAO;
import com.DAO.ProductoDAO;
import com.model.Producto;

@WebServlet("/productos")
public class ProductoController extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ProductoDAO dao = new ProductoDAO();

	protected void doGet(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

		
	    req.setAttribute("lista", dao.listar());
	    req.setAttribute("contenido", "productos.jsp");
	    req.getRequestDispatcher("home.jsp").forward(req, res); 
	}

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    String accion = req.getParameter("accion");

	    switch (accion) {

	        case "agregar":
	            Producto p = new Producto();
	            p.setNombre(req.getParameter("nombre"));
	            p.setDescripcion(req.getParameter("descripcion"));
	            dao.agregar(p);
	            break;

	        case "aumentar":
	            int id = Integer.parseInt(req.getParameter("id"));
	            int cantidad = Integer.parseInt(req.getParameter("cantidad"));
	            boolean exito = dao.aumentarInventario(id, cantidad);
	            if (exito) {
	                String idUsuario = (String) req.getSession().getAttribute("idUsuario");
	                MovimientoDAO movDAO = new MovimientoDAO();
	                movDAO.registrarMovimiento(id, idUsuario, "1");
	            } else { 
	            	
	                req.getSession().setAttribute("error", "No se pudo aumentar el inventario. El producto puede estar inactivo.");
	            }
	            break;

	        case "estatus":
	            int idE = Integer.parseInt(req.getParameter("id"));
	            boolean activo = Boolean.parseBoolean(req.getParameter("activo"));
	            dao.cambiarEstatus(idE, activo);
	            break;
	    }

	    res.sendRedirect("productos");
	}
}
