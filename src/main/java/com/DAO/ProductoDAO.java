package com.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.model.Movimiento;
import com.model.Producto;

public class ProductoDAO {

    // Listar todos (activos + inactivos)
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM Productos";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                com.model.Producto p = new Producto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getInt("cantidad"),
                    rs.getBoolean("estatus")
                );
                lista.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Agregar producto
    public void agregar(Producto p) {
        String sql = "INSERT INTO Productos (nombre, descripcion, cantidad, estatus) VALUES (?,?,0,1)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Aumentar inventario
    public boolean aumentarInventario(int id, int cantidad) {
        String sql = "UPDATE Productos SET cantidad = cantidad + ? WHERE id = ? AND estatus = 1";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cantidad);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Cambiar estatus (baja/activación)
    public void cambiarEstatus(int id, boolean estatus) {
        String sql = "UPDATE Productos SET estatus = ? WHERE id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, estatus);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
 // Lista solo productos activos
    public List<Producto> listarActivos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Productos WHERE estatus = 1";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { 
                Producto p = new Producto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setCantidad(rs.getInt("cantidad"));
                p.setEstatus(rs.getBoolean("estatus"));
                lista.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Registrar salida
    public boolean registrarSalida(int id, int cantidad) {
        String sqlCheck = "SELECT cantidad FROM Productos WHERE id = ?";
        String sqlUpdate = "UPDATE Productos SET cantidad = cantidad - ? WHERE id = ?";
        String sqlSalida = "INSERT INTO SalidasProductos(producto_id, cantidad) VALUES (?, ?)";

        try (Connection con = DBUtil.getConnection()) {

            // Validar cantidad disponible
            PreparedStatement psCheck = con.prepareStatement(sqlCheck);
            psCheck.setInt(1, id);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                int actual = rs.getInt("cantidad");

                if (cantidad > actual) {
                    return false; // ERROR
                }
            }

            // Actualizar inventario
            PreparedStatement psUpdate = con.prepareStatement(sqlUpdate);
            psUpdate.setInt(1, cantidad);
            psUpdate.setInt(2, id);
            psUpdate.executeUpdate();

            // Registrar salida
            PreparedStatement psSalida = con.prepareStatement(sqlSalida);
            psSalida.setInt(1, id);
            psSalida.setInt(2, cantidad);
            psSalida.executeUpdate();

            return true;

        } catch (Exception e) { e.printStackTrace(); return false; }
    }
    public void registrarMovimiento(int productoId, String tipo, int cantidad, String usuario) {
        String sql = "INSERT INTO MovimientosInventario (producto_id, tipo, cantidad, usuario) VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productoId);
            ps.setString(2, tipo);
            ps.setInt(3, cantidad);
            ps.setString(4, usuario);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Movimiento> listar(String tipo) {
        
        List<Movimiento> lista = new ArrayList<>();

        String sql = "SELECT m.*, p.nombre AS producto "
                   + "FROM MovimientosInventario m "
                   + "INNER JOIN Producto p ON m.producto_id = p.id ";

        if (!tipo.equals("0")) {
            sql += "WHERE tipo = ? ";
        }

        sql += "ORDER BY fecha DESC";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (!tipo.equals("0")) {
                ps.setString(1, tipo);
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

}
