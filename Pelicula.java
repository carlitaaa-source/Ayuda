package modelo;

public class Pelicula {

	private String pelicula_id;
    private String titulo;
    private int clasificacion_id;
    private int genero_id;
    private String duracion;
    private String idioma;

    // DERIVADOS
    private String clasificacion;
    private String genero;
    
    public Pelicula() {
    }

	public Pelicula(String pelicula_id, String titulo, int clasificacion_id, int genero_id, String duracion,
			String idioma, String clasificacion, String genero) {
		this.pelicula_id = pelicula_id;
		this.titulo = titulo;
		this.clasificacion_id = clasificacion_id;
		this.genero_id = genero_id;
		this.duracion = duracion;
		this.idioma = idioma;
		this.clasificacion = clasificacion;
		this.genero = genero;
	}

	public String getPelicula_id() {
		return pelicula_id;
	}

	public void setPelicula_id(String pelicula_id) {
		this.pelicula_id = pelicula_id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getClasificacion_id() {
		return clasificacion_id;
	}

	public void setClasificacion_id(int clasificacion_id) {
		this.clasificacion_id = clasificacion_id;
	}

	public int getGenero_id() {
		return genero_id;
	}

	public void setGenero_id(int genero_id) {
		this.genero_id = genero_id;
	}

	public String getDuracion() {
		return duracion;
	}

	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}

	public String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}

	public String getClasificacion() {
		return clasificacion;
	}

	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}
    
    
}
