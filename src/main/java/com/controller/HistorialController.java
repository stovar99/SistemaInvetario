package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.MovimientoDAO;

@WebServlet("/historial")
public class HistorialController extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private MovimientoDAO dao = new MovimientoDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String tipo = req.getParameter("tipo");
        if (tipo == null) tipo = "0";

        req.setAttribute("lista", dao.listar(tipo));
        req.setAttribute("tipo", tipo);
        req.setAttribute("contenido", "historial.jsp");
        req.getRequestDispatcher("home.jsp").forward(req, res);
    }
}
