package interfaces;

import java.util.List;
import modelo.Entrada;

public interface IntEntradas {

    public int crearEntrada(Entrada entrada);
    public List<Entrada> listarEntradas();
    public Entrada obtenerEntrada(String id); // obtener por entrada_id
    public int actualizarEntrada(Entrada entrada);
    public int eliminarEntrada(String entrada_id);
    public List<Entrada> buscarEntradasPorUsuario(String usuario_id);
}
