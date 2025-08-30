package interfaces;

import java.util.List;
import modelo.Usuario;

public interface IntUsuarios {

    public Usuario login(String username, String clave);    
    public int crearUsuario(Usuario usuario);
    public List<Usuario> listarUsuario();
    public Usuario obtenerUsuario(String id);
    public int actualizarUsuario(Usuario usuario);
    public int eliminarUsuario(String usuario_id);
}
