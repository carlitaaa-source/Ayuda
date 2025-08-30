package interfaces;

import java.util.List;
import modelo.Ticket;

public interface IntTickets {

    public int crearTicket(Ticket ticket);
    public List<Ticket> listarTickets();
    public Ticket obtenerTicket(String id); // obtener por ticket_id
    public int actualizarTicket(Ticket ticket);
    public int eliminarTicket(String ticket_id);
    public List<Ticket> buscarTicketsPorUsuario(String usuario_id);
}
