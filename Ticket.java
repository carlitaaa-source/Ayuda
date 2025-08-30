package modelo;
import java.util.Date;

public class Ticket {
		private String ticket_id;
	    private String usuario_id;
	    private Date fecha_venta;
	    private double total;

	    // DERIVADOS
	    private String nombreCliente;

		public String getTicket_id() {
			return ticket_id;
		}

		public void setTicket_id(String ticket_id) {
			this.ticket_id = ticket_id;
		}

		public String getUsuario_id() {
			return usuario_id;
		}

		public void setUsuario_id(String usuario_id) {
			this.usuario_id = usuario_id;
		}

		public Date getFecha_venta() {
			return fecha_venta;
		}

		public void setFecha_venta(Date fecha_venta) {
			this.fecha_venta = fecha_venta;
		}

		public double getTotal() {
			return total;
		}

		public void setTotal(double total) {
			this.total = total;
		}

		public String getNombreCliente() {
			return nombreCliente;
		}

		public void setNombreCliente(String nombreCliente) {
			this.nombreCliente = nombreCliente;
		}
	    
	    
}
