package procesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import util.MysqlConexion;
import interfaces.IntEntradas;
import modelo.Entrada;

public class GestionEntradas implements IntEntradas {

    @Override
    public int crearEntrada(Entrada e) {
        int resultado = 0;
        String sql = "INSERT INTO TB_ENTRADAS(entrada_id, usuario_id, funcion_id, precio_entrada) VALUES (?, ?, ?, ?)";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getEntrada_id());
            ps.setString(2, e.getUsuario_id());
            ps.setString(3, e.getFuncion_id());
            ps.setDouble(4, e.getPrecio_entrada());

            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al crear entrada: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    public List<Entrada> listarEntradas() {
        List<Entrada> lista = new ArrayList<>();
        String sql = "SELECT * FROM TB_ENTRADAS";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Entrada e = new Entrada();
                e.setEntrada_id(rs.getString("entrada_id"));
                e.setUsuario_id(rs.getString("usuario_id"));
                e.setFuncion_id(rs.getString("funcion_id"));
                e.setPrecio_entrada(rs.getDouble("precio_entrada")); 
            }
        } catch (SQLException ex) {
            System.out.println("Error al listar entradas: " + ex.getMessage());
        }
        return lista;
    }

    @Override
    public Entrada obtenerEntrada(String id) {
        Entrada e = null;
        String sql = "SELECT * FROM TB_ENTRADAS WHERE entrada_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    e = new Entrada();
                    e.setEntrada_id(rs.getString("entrada_id"));
                    e.setUsuario_id(rs.getString("usuario_id"));
                    e.setFuncion_id(rs.getString("funcion_id"));
                    e.setPrecio_entrada(rs.getDouble("precio_entrada"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al obtener entrada: " + ex.getMessage());
        }
        return e;
    }

    @Override
    public int actualizarEntrada(Entrada e) {
        int resultado = 0;
        String sql = "UPDATE TB_ENTRADAS SET usuario_id=?, funcion_id=?, precio_entrada=? WHERE entrada_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getUsuario_id());
            ps.setString(2, e.getFuncion_id());
            ps.setDouble(3, e.getPrecio_entrada());
            ps.setString(4, e.getEntrada_id());

            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al actualizar entrada: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    public int eliminarEntrada(String id) {
        int resultado = 0;
        String sql = "DELETE FROM TB_ENTRADAS WHERE entrada_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al eliminar entrada: " + ex.getMessage());
        }
        return resultado;
    }

	@Override
	public List<Entrada> buscarEntradasPorUsuario(String usuario_id) {
		return null;
	}
}
