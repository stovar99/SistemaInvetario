package com.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.MovimientoDAO;
import com.DAO.ProductoDAO;
import com.model.Producto;

@WebServlet("/salidas")
public class SalidaController extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ProductoDAO dao = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

    	List<Producto> lista = dao.listarActivos();
    	req.setAttribute("lista", lista);
        req.setAttribute("contenido", "salidas.jsp");
        req.getRequestDispatcher("home.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
    	
    	 int id = Integer.parseInt(req.getParameter("id"));
    	    int cantidad = Integer.parseInt(req.getParameter("cantidad"));

    	    if (cantidad <= 0) {
    	        req.getSession().setAttribute("error", "La cantidad debe ser mayor a cero");
    	        res.sendRedirect("salidas");
    	        return;
    	    }

    	    boolean ok = dao.registrarSalida(id, cantidad);

    	    if (!ok) {
    	        req.getSession().setAttribute("error", "La cantidad solicitada es mayor a la disponible");
    	    } else {
    	    	String idUsuario = (String) req.getSession().getAttribute("idUsuario");
    	        MovimientoDAO movDAO = new MovimientoDAO();
    	        movDAO.registrarMovimiento(id, idUsuario, "2");
    	    }
    	    res.sendRedirect("salidas");
    }
}
