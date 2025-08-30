package procesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import util.MysqlConexion;
import interfaces.IntPeliculas;
import modelo.Pelicula;

public class GestionPeliculas implements IntPeliculas {

    @Override
    public int crearPelicula(Pelicula p) {
        int resultado = 0;
        String sql = "INSERT INTO TB_PELICULAS(pelicula_id, titulo, clasificacion_id, genero_id, duracion, idioma) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getPelicula_id());
            ps.setString(2, p.getTitulo());
            ps.setInt(3, p.getClasificacion_id());
            ps.setInt(4, p.getGenero_id());
            ps.setString(5, p.getDuracion());
            ps.setString(6, p.getIdioma());

            resultado = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al crear película: " + e.getMessage());
        }
        return resultado;
    }

    @Override
    public List<Pelicula> listarPeliculas() {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * FROM TB_PELICULAS";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pelicula p = new Pelicula();
                p.setPelicula_id(rs.getString("pelicula_id"));
                p.setTitulo(rs.getString("titulo"));
                p.setClasificacion_id(rs.getInt("clasificacion_id"));
                p.setGenero_id(rs.getInt("genero_id"));
                p.setDuracion(rs.getString("duracion"));
                p.setIdioma(rs.getString("idioma"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar películas: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public Pelicula obtenerPelicula(String id) {
        Pelicula p = null;
        String sql = "SELECT * FROM TB_PELICULAS WHERE pelicula_id = ?";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Pelicula();
                    p.setPelicula_id(rs.getString("pelicula_id"));
                    p.setTitulo(rs.getString("titulo"));
                    p.setClasificacion_id(rs.getInt("clasificacion_id"));
                    p.setGenero_id(rs.getInt("genero_id"));
                    p.setDuracion(rs.getString("duracion"));
                    p.setIdioma(rs.getString("idioma"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener película: " + e.getMessage());
        }
        return p;
    }

    @Override
    public int actualizarPelicula(Pelicula p) {
        int resultado = 0;
        String sql = "UPDATE TB_PELICULAS SET titulo=?, clasificacion_id=?, genero_id=?, duracion=?, idioma=? WHERE pelicula_id=?";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getTitulo());
            ps.setInt(2, p.getClasificacion_id());
            ps.setInt(3, p.getGenero_id());
            ps.setString(4, p.getDuracion());
            ps.setString(5, p.getIdioma());
            ps.setString(6, p.getPelicula_id());

            resultado = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar película: " + e.getMessage());
        }
        return resultado;
    }

    @Override
    public int eliminarPelicula(String id) {
        int resultado = 0;
        String sql = "DELETE FROM TB_PELICULAS WHERE pelicula_id=?";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            resultado = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar película: " + e.getMessage());
        }
        return resultado;
    }

    @Override
    public List<Pelicula> buscarPeliculaPorTitulo(String titulo) {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * FROM TB_PELICULAS WHERE titulo LIKE ?";
        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + titulo + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pelicula p = new Pelicula();
                    p.setPelicula_id(rs.getString("pelicula_id"));
                    p.setTitulo(rs.getString("titulo"));
                    p.setClasificacion_id(rs.getInt("clasificacion_id"));
                    p.setGenero_id(rs.getInt("genero_id"));
                    p.setDuracion(rs.getString("duracion"));
                    p.setIdioma(rs.getString("idioma"));
                    lista.add(p);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar película: " + e.getMessage());
        }
        return lista;
    }
}
