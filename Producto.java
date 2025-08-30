package modelo;

public class Producto {
	private String producto_id;
    private String nombre_producto;
    private int tipo_producto_id;
    private String descripcion;
    private double precio_producto;
    private int stock;

    // DERIVADOS
    private String nombreTipo;
    
    public Producto(){
    }

	public Producto(String producto_id, String nombre_producto, int tipo_producto_id, String descripcion,
			double precio_producto, int stock, String nombreTipo) {
		this.producto_id = producto_id;
		this.nombre_producto = nombre_producto;
		this.tipo_producto_id = tipo_producto_id;
		this.descripcion = descripcion;
		this.precio_producto = precio_producto;
		this.stock = stock;
		this.nombreTipo = nombreTipo;
	}

	public String getProducto_id() {
		return producto_id;
	}

	public void setProducto_id(String producto_id) {
		this.producto_id = producto_id;
	}

	public String getNombre_producto() {
		return nombre_producto;
	}

	public void setNombre_producto(String nombre_producto) {
		this.nombre_producto = nombre_producto;
	}

	public int getTipo_producto_id() {
		return tipo_producto_id;
	}

	public void setTipo_producto_id(int tipo_producto_id) {
		this.tipo_producto_id = tipo_producto_id;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public double getPrecio_producto() {
		return precio_producto;
	}

	public void setPrecio_producto(double precio_producto) {
		this.precio_producto = precio_producto;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public String getNombreTipo() {
		return nombreTipo;
	}

	public void setNombreTipo(String nombreTipo) {
		this.nombreTipo = nombreTipo;
	}
    
    
}
