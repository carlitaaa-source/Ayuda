package procesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import util.MysqlConexion;
import interfaces.IntTickets;
import modelo.Ticket;

public class GestionTickets implements IntTickets {

    @Override
    public int crearTicket(Ticket t) {
        int resultado = 0;
        String sql = "INSERT INTO TB_TICKETS(ticket_id, usuario_id, fecha_venta, total) VALUES (?, ?, ?, ?)";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getTicket_id());
            ps.setString(2, t.getUsuario_id());
            ps.setTimestamp(3, (Timestamp) t.getFecha_venta());
            ps.setDouble(4, t.getTotal()); // ahora double

            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al crear ticket: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    public List<Ticket> listarTickets() {
        List<Ticket> lista = new ArrayList<>();
        String sql = "SELECT * FROM TB_TICKETS";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ticket t = new Ticket();
                t.setTicket_id(rs.getString("ticket_id"));
                t.setUsuario_id(rs.getString("usuario_id"));
                t.setFecha_venta(rs.getTimestamp("fecha_venta"));
                t.setTotal(rs.getDouble("total")); // ahora double
                lista.add(t);
            }
        } catch (SQLException ex) {
            System.out.println("Error al listar tickets: " + ex.getMessage());
        }
        return lista;
    }

    @Override
    public Ticket obtenerTicket(String id) {
        Ticket t = null;
        String sql = "SELECT * FROM TB_TICKETS WHERE ticket_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    t = new Ticket();
                    t.setTicket_id(rs.getString("ticket_id"));
                    t.setUsuario_id(rs.getString("usuario_id"));
                    t.setFecha_venta(rs.getTimestamp("fecha_venta"));
                    t.setTotal(rs.getDouble("total")); // ahora double
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al obtener ticket: " + ex.getMessage());
        }
        return t;
    }

    @Override
    public int actualizarTicket(Ticket t) {
        int resultado = 0;
        String sql = "UPDATE TB_TICKETS SET usuario_id=?, fecha_venta=?, total=? WHERE ticket_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getUsuario_id());
            ps.setTimestamp(2, (Timestamp) t.getFecha_venta());
            ps.setDouble(3, t.getTotal()); // ahora double
            ps.setString(4, t.getTicket_id());

            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al actualizar ticket: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    public int eliminarTicket(String id) {
        int resultado = 0;
        String sql = "DELETE FROM TB_TICKETS WHERE ticket_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al eliminar ticket: " + ex.getMessage());
        }
        return resultado;
    }

	@Override
	public List<Ticket> buscarTicketsPorUsuario(String usuario_id) {
		// TODO Auto-generated method stub
		return null;
	}
}
