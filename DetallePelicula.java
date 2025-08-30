package modelo;

public class DetallePelicula {
	private String pelicula_id;
    private String sinopsis;
    private String director;

    private String tituloPelicula;
    
    public DetallePelicula(){
    }

	public DetallePelicula(String pelicula_id, String sinopsis, String director, String tituloPelicula) {
		this.pelicula_id = pelicula_id;
		this.sinopsis = sinopsis;
		this.director = director;
		this.tituloPelicula = tituloPelicula;
	}

	public String getPelicula_id() {
		return pelicula_id;
	}

	public void setPelicula_id(String pelicula_id) {
		this.pelicula_id = pelicula_id;
	}

	public String getSinopsis() {
		return sinopsis;
	}

	public void setSinopsis(String sinopsis) {
		this.sinopsis = sinopsis;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public String getTituloPelicula() {
		return tituloPelicula;
	}

	public void setTituloPelicula(String tituloPelicula) {
		this.tituloPelicula = tituloPelicula;
	}
    
    
}
