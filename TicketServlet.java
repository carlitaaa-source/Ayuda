package servlet;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import procesos.GestionTickets;
import modelo.Ticket;

@WebServlet("/tickets")
public class TicketServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private GestionTickets gestion = new GestionTickets();

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "listar";

        switch (action) {
            case "crear":
                Ticket t = new Ticket();
                t.setTicket_id(request.getParameter("ticket_id"));
                t.setUsuario_id(request.getParameter("usuario_id"));

                String fechaStr = request.getParameter("fecha_venta");
                fechaStr = fechaStr.replace("T", " ") + ":00";
                t.setFecha_venta(Timestamp.valueOf(fechaStr));

                double total = 0;
                try {
                    total = Double.parseDouble(request.getParameter("total"));
                } catch (NumberFormatException e) {
                    total = 0;
                }
                t.setTotal(total);

                gestion.crearTicket(t);
                response.sendRedirect("tickets?action=listar");
                break;

            case "listar":
                List<Ticket> lista = gestion.listarTickets();
                request.setAttribute("tickets", lista);
                request.getRequestDispatcher("tickets.jsp").forward(request, response);
                break;

            case "eliminar":
                String id = request.getParameter("ticket_id");
                gestion.eliminarTicket(id);
                response.sendRedirect("tickets?action=listar");
                break;
        }
    }
}
