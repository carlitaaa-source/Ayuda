package procesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import util.MysqlConexion;
import interfaces.IntFunciones;
import modelo.Funcion;

public class GestionFunciones implements IntFunciones {

    @Override
    public int crearFuncion(Funcion f) {
        int resultado = 0;
        String sql = "INSERT INTO TB_FUNCIONES(funcion_id, pelicula_id, sala_id, fecha_hora, asientos_disponibles) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getFuncion_id());
            ps.setString(2, f.getPelicula_id());
            ps.setString(3, f.getSala_id());
            ps.setTimestamp(4, (Timestamp) f.getFecha_hora());
            ps.setInt(5, f.getAsientos_disponibles());

            resultado = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al crear función: " + e.getMessage());
        }
        return resultado;
    }

    @Override
    public List<Funcion> listarFunciones() {
        List<Funcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM TB_FUNCIONES";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Funcion f = new Funcion();
                f.setFuncion_id(rs.getString("funcion_id"));
                f.setPelicula_id(rs.getString("pelicula_id"));
                f.setSala_id(rs.getString("sala_id"));
                f.setFecha_hora(rs.getTimestamp("fecha_hora"));
                f.setAsientos_disponibles(rs.getInt("asientos_disponibles"));
                lista.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar funciones: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public Funcion obtenerFuncion(String id) {
        Funcion f = null;
        String sql = "SELECT * FROM TB_FUNCIONES WHERE funcion_id = ?";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    f = new Funcion();
                    f.setFuncion_id(rs.getString("funcion_id"));
                    f.setPelicula_id(rs.getString("pelicula_id"));
                    f.setSala_id(rs.getString("sala_id"));
                    f.setFecha_hora(rs.getTimestamp("fecha_hora"));
                    f.setAsientos_disponibles(rs.getInt("asientos_disponibles"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener función: " + e.getMessage());
        }
        return f;
    }

    @Override
    public int actualizarFuncion(Funcion f) {
        int resultado = 0;
        String sql = "UPDATE TB_FUNCIONES SET pelicula_id=?, sala_id=?, fecha_hora=?, asientos_disponibles=? WHERE funcion_id=?";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getPelicula_id());
            ps.setString(2, f.getSala_id());
            ps.setTimestamp(3, (Timestamp) f.getFecha_hora());
            ps.setInt(4, f.getAsientos_disponibles());
            ps.setString(5, f.getFuncion_id());

            resultado = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar función: " + e.getMessage());
        }
        return resultado;
    }

    @Override
    public int eliminarFuncion(String id) {
        int resultado = 0;
        String sql = "DELETE FROM TB_FUNCIONES WHERE funcion_id=?";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            resultado = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar función: " + e.getMessage());
        }
        return resultado;
    }

    @Override
    public List<Funcion> buscarFuncionesPorPelicula(String pelicula_id) {
        List<Funcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM TB_FUNCIONES WHERE pelicula_id=?";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, pelicula_id);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Funcion f = new Funcion();
                    f.setFuncion_id(rs.getString("funcion_id"));
                    f.setPelicula_id(rs.getString("pelicula_id"));
                    f.setSala_id(rs.getString("sala_id"));
                    f.setFecha_hora(rs.getTimestamp("fecha_hora"));
                    f.setAsientos_disponibles(rs.getInt("asientos_disponibles"));
                    lista.add(f);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar funciones: " + e.getMessage());
        }
        return lista;
    }
}
