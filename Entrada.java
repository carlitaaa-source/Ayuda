package modelo;

public class Entrada {
	private String entrada_id;
    private String usuario_id;
    private String funcion_id;
    private double precio_entrada;

    // DERIVADOS
    private String nombreCliente;
    private String tituloPelicula;
    private String fechaHoraFuncionStr;
    
    public Entrada() {
    }
    
	public Entrada(String entrada_id, String usuario_id, String funcion_id, double precio_entrada, String nombreCliente,
			String tituloPelicula, String fechaHoraFuncionStr) {
		
		this.entrada_id = entrada_id;
		this.usuario_id = usuario_id;
		this.funcion_id = funcion_id;
		this.precio_entrada = precio_entrada;
		this.nombreCliente = nombreCliente;
		this.tituloPelicula = tituloPelicula;
		this.fechaHoraFuncionStr = fechaHoraFuncionStr;
	}

	public String getEntrada_id() {
		return entrada_id;
	}

	public void setEntrada_id(String entrada_id) {
		this.entrada_id = entrada_id;
	}

	public String getUsuario_id() {
		return usuario_id;
	}

	public void setUsuario_id(String usuario_id) {
		this.usuario_id = usuario_id;
	}

	public String getFuncion_id() {
		return funcion_id;
	}

	public void setFuncion_id(String funcion_id) {
		this.funcion_id = funcion_id;
	}

	public double getPrecio_entrada() {
		return precio_entrada;
	}

	public void setPrecio_entrada(double precio_entrada) {
		this.precio_entrada = precio_entrada;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getTituloPelicula() {
		return tituloPelicula;
	}

	public void setTituloPelicula(String tituloPelicula) {
		this.tituloPelicula = tituloPelicula;
	}

	public String getFechaHoraFuncionStr() {
		return fechaHoraFuncionStr;
	}

	public void setFechaHoraFuncionStr(String fechaHoraFuncionStr) {
		this.fechaHoraFuncionStr = fechaHoraFuncionStr;
	}
    
    
}
