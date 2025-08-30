package interfaces;

import java.util.List;
import modelo.DetalleTicket;

public interface IntTicketDetalle {

    public int crearTicketDetalle(DetalleTicket detalle);
    public List<DetalleTicket> listarTicketDetalles();
    public DetalleTicket obtenerTicketDetalle(int id); 
    public int actualizarTicketDetalle(DetalleTicket detalle);
    public int eliminarTicketDetalle(int id);    
    public List<DetalleTicket> buscarDetallesPorTicket(String ticket_id);
}
