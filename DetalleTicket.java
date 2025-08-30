package modelo;

public class DetalleTicket {
	 private int ticket_detalle_id;
	 private String ticket_id;
	 private String entrada_id;
	 private String producto_id;
	 private int cantidad;
	 private double precio_unitario;
	 private double sub_total;

	 private String nombreProducto;
	 private String tituloPelicula;
	 public int getTicket_detalle_id() {
		 return ticket_detalle_id;
	 }
	 public void setTicket_detalle_id(int ticket_detalle_id) {
		 this.ticket_detalle_id = ticket_detalle_id;
	 }
	 public String getTicket_id() {
		 return ticket_id;
	 }
	 public void setTicket_id(String ticket_id) {
		 this.ticket_id = ticket_id;
	 }
	 public String getEntrada_id() {
		 return entrada_id;
	 }
	 public void setEntrada_id(String entrada_id) {
		 this.entrada_id = entrada_id;
	 }
	 public String getProducto_id() {
		 return producto_id;
	 }
	 public void setProducto_id(String producto_id) {
		 this.producto_id = producto_id;
	 }
	 public int getCantidad() {
		 return cantidad;
	 }
	 public void setCantidad(int cantidad) {
		 this.cantidad = cantidad;
	 }
	 public double getPrecio_unitario() {
		 return precio_unitario;
	 }
	 public void setPrecio_unitario(double precio_unitario) {
		 this.precio_unitario = precio_unitario;
	 }
	 public double getSub_total() {
		 return sub_total;
	 }
	 public void setSub_total(double sub_total) {
		 this.sub_total = sub_total;
	 }
	 public String getNombreProducto() {
		 return nombreProducto;
	 }
	 public void setNombreProducto(String nombreProducto) {
		 this.nombreProducto = nombreProducto;
	 }
	 public String getTituloPelicula() {
		 return tituloPelicula;
	 }
	 public void setTituloPelicula(String tituloPelicula) {
		 this.tituloPelicula = tituloPelicula;
	 }
	 
	 
}
