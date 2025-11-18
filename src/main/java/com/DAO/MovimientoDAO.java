package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Movimiento;

public class MovimientoDAO {
	private Connection con;
    private String sql;
    private PreparedStatement ps;
    
	public List<Movimiento> listar(String tipo) {
	    
	    List<Movimiento> lista = new ArrayList<>();

	    String sql = "SELECT m.*, p.nombre AS producto, u.nombre AS usuario "
	               + "FROM MovimientosInventario m "
	               + "INNER JOIN Productos p ON m.producto_id = p.id "
	               + "INNER JOIN usuarios u ON m.idUsuario = u.idUsuario ";

	    if (!tipo.equals("0")) {
	        sql += "WHERE m.tipo = ? ";
	    }

	    sql += "ORDER BY fecha DESC";

	    try (Connection con = DBUtil.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        if (!tipo.equals("0")) {
	        	ps.setInt(1, Integer.parseInt(tipo));
	        }

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Movimiento m = new Movimiento();
	            m.setId(rs.getInt("id"));
	            m.setProducto(rs.getString("producto"));
	            m.setTipo(rs.getInt("tipo"));
	            m.setUsuario(rs.getString("usuario"));
	            m.setFecha(rs.getTimestamp("fecha"));
	            lista.add(m);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return lista;
	}
	public void registrarMovimiento(int idProducto, String usuario, String tipo) {
        try {
            con = DBUtil.getConnection();
            sql = "INSERT INTO MovimientosInventario(producto_id, idUsuario, tipo) VALUES (?,?,?)";
            ps = con.prepareStatement(sql);

            ps.setInt(1, idProducto);
            ps.setString(2, usuario);
            ps.setString(3, tipo);

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
