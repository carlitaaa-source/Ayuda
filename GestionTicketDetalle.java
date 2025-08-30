package procesos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import util.MysqlConexion;
import interfaces.IntTicketDetalle;
import modelo.DetalleTicket;

public class GestionTicketDetalle implements IntTicketDetalle {

    @Override
    public int crearTicketDetalle(DetalleTicket td) {
        int resultado = 0;
        String sql = "INSERT INTO TB_TICKET_DDetalleTicketETALLES(ticket_id, entrada_id, producto_id, cantidad, precio_unitario, sub_total) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, td.getTicket_id());
            ps.setString(2, td.getEntrada_id());
            ps.setString(3, td.getProducto_id());
            ps.setInt(4, td.getCantidad());
            ps.setDouble(5, td.getPrecio_unitario());
            ps.setDouble(6, td.getSub_total());

            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al crear ticket detalle: " + ex.getMessage());
        }
        return resultado;
    }

    @Override
    public List<DetalleTicket> listarTicketDetalles() {
        List<DetalleTicket> lista = new ArrayList<>();
        String sql = "SELECT * FROM TB_TICKET_DETALLES";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
            	DetalleTicket td = new DetalleTicket();
                td.setTicket_detalle_id(rs.getInt("ticket_detalle_id"));
                td.setTicket_id(rs.getString("ticket_id"));
                td.setEntrada_id(rs.getString("entrada_id"));
                td.setProducto_id(rs.getString("producto_id"));
                td.setCantidad(rs.getInt("cantidad"));
                td.setPrecio_unitario(rs.getDouble("precio_unitario"));
                td.setSub_total(rs.getDouble("sub_total"));
                lista.add(td);
            }
        } catch (SQLException ex) {
            System.out.println("Error al listar ticket detalles: " + ex.getMessage());
        }
        return lista;
    }

    @Override
    public int eliminarTicketDetalle(int id) {
        int resultado = 0;
        String sql = "DELETE FROM TB_TICKET_DETALLES WHERE ticket_detalle_id=?";

        try (Connection con = MysqlConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            resultado = ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al eliminar ticket detalle: " + ex.getMessage());
        }
        return resultado;
    }

	@Override
	public DetalleTicket obtenerTicketDetalle(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int actualizarTicketDetalle(DetalleTicket detalle) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<DetalleTicket> buscarDetallesPorTicket(String ticket_id) {
		// TODO Auto-generated method stub
		return null;
	}
}
