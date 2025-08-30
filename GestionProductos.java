package procesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import util.MysqlConexion;
import interfaces.IntProductos;
import modelo.Producto;

public class GestionProductos implements IntProductos {

    @Override
    public int crearProducto(Producto p) {
        int resultado = 0;
        String sql = "INSERT INTO TB_PRODUCTOS(producto_id, nombre_producto, tipo_producto_id, descripcion, precio_producto, stock) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getProducto_id());
            ps.setString(2, p.getNombre_producto());
            ps.setInt(3, p.getTipo_producto_id());
            ps.setString(4, p.getDescripcion());
            ps.setDouble(5, p.getPrecio_producto()); // ahora double
            ps.setInt(6, p.getStock());

            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al crear producto: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM TB_PRODUCTOS";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                p.setProducto_id(rs.getString("producto_id"));
                p.setNombre_producto(rs.getString("nombre_producto"));
                p.setTipo_producto_id(rs.getInt("tipo_producto_id"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecio_producto(rs.getDouble("precio_producto")); // ahora double
                p.setStock(rs.getInt("stock"));
                lista.add(p);
            }
        } catch (SQLException ex) {
            System.out.println("Error al listar productos: " + ex.getMessage());
        }
        return lista;
    }

    @Override
    public Producto obtenerProducto(String id) {
        Producto p = null;
        String sql = "SELECT * FROM TB_PRODUCTOS WHERE producto_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Producto();
                    p.setProducto_id(rs.getString("producto_id"));
                    p.setNombre_producto(rs.getString("nombre_producto"));
                    p.setTipo_producto_id(rs.getInt("tipo_producto_id"));
                    p.setDescripcion(rs.getString("descripcion"));
                    p.setPrecio_producto(rs.getDouble("precio_producto")); // ahora double
                    p.setStock(rs.getInt("stock"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al obtener producto: " + ex.getMessage());
        }
        return p;
    }

    @Override
    public int actualizarProducto(Producto p) {
        int resultado = 0;
        String sql = "UPDATE TB_PRODUCTOS SET nombre_producto=?, tipo_producto_id=?, descripcion=?, precio_producto=?, stock=? WHERE producto_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre_producto());
            ps.setInt(2, p.getTipo_producto_id());
            ps.setString(3, p.getDescripcion());
            ps.setDouble(4, p.getPrecio_producto()); // ahora double
            ps.setInt(5, p.getStock());
            ps.setString(6, p.getProducto_id());

            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al actualizar producto: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    public int eliminarProducto(String id) {
        int resultado = 0;
        String sql = "DELETE FROM TB_PRODUCTOS WHERE producto_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al eliminar producto: " + ex.getMessage());
        }
        return resultado;
    }

	@Override
	public List<Producto> buscarProductosPorNombre(String nombre) {
		return null;
	}
}
