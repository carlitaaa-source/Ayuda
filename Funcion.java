package modelo;
import java.util.Date;

public class Funcion {
	private String funcion_id;
    private String pelicula_id;
    private String sala_id;
    private Date fecha_hora;
    private int asientos_disponibles;

    // DERIVADOS
    private String tituloPelicula;

    public Funcion() {
    }
    
	public Funcion(String funcion_id, String pelicula_id, String sala_id, Date fecha_hora, int asientos_disponibles,
			String tituloPelicula) {
		this.funcion_id = funcion_id;
		this.pelicula_id = pelicula_id;
		this.sala_id = sala_id;
		this.fecha_hora = fecha_hora;
		this.asientos_disponibles = asientos_disponibles;
		this.tituloPelicula = tituloPelicula;
	}

	public String getFuncion_id() {
		return funcion_id;
	}

	public void setFuncion_id(String funcion_id) {
		this.funcion_id = funcion_id;
	}

	public String getPelicula_id() {
		return pelicula_id;
	}

	public void setPelicula_id(String pelicula_id) {
		this.pelicula_id = pelicula_id;
	}

	public String getSala_id() {
		return sala_id;
	}

	public void setSala_id(String sala_id) {
		this.sala_id = sala_id;
	}

	public Date getFecha_hora() {
		return fecha_hora;
	}

	public void setFecha_hora(Date fecha_hora) {
		this.fecha_hora = fecha_hora;
	}

	public int getAsientos_disponibles() {
		return asientos_disponibles;
	}

	public void setAsientos_disponibles(int asientos_disponibles) {
		this.asientos_disponibles = asientos_disponibles;
	}

	public String getTituloPelicula() {
		return tituloPelicula;
	}

	public void setTituloPelicula(String tituloPelicula) {
		this.tituloPelicula = tituloPelicula;
	}
    
    
}
