package com.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.ProductoDAO;
import com.model.Producto;

@WebServlet("/home")
public class HomeController extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    String view = req.getParameter("view");

	    if (view == null) {
	        req.setAttribute("contenido", "inicio.jsp");
	    } 
	    else if (view.equals("productos")) {
	    	ProductoDAO dao = new ProductoDAO();
	    	List<Producto> lista = dao.listar();
	    	req.setAttribute("productos", lista);
	    	req.setAttribute("contenido", "productos.jsp");
	    }
	    else if (view.equals("salidas")) {
	        req.setAttribute("contenido", "salidas.jsp");
	    }

	    req.getRequestDispatcher("home.jsp").forward(req, resp);
	}

}
