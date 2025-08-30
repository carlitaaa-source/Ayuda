package interfaces;

import java.util.List;
import modelo.Funcion;

public interface IntFunciones {

    public int crearFuncion(Funcion funcion);
    public List<Funcion> listarFunciones();
    public Funcion obtenerFuncion(String id); // obtener por funcion_id
    public int actualizarFuncion(Funcion funcion);
    public int eliminarFuncion(String funcion_id);
    public List<Funcion> buscarFuncionesPorPelicula(String tituloPelicula);
}
