package interfaces;

import java.util.List;
import modelo.Pelicula;

public interface IntPeliculas {

    public int crearPelicula(Pelicula pelicula);
    public List<Pelicula> listarPeliculas();
    public Pelicula obtenerPelicula(String id);
    public int actualizarPelicula(Pelicula pelicula);
    public int eliminarPelicula(String pelicula_id);
    public List<Pelicula> buscarPeliculaPorTitulo(String titulo);
}

