package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.DAOFactory;
import interfaces.IntUsuarios;
import modelo.Usuario;
import util.Constantes;
import util.SessionProject;

@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private IntUsuarios gestionUsuario;

    @Override
    public void init() throws ServletException {
        gestionUsuario = DAOFactory.getDAOFactory(DAOFactory.MYSQL).getUsuario();
    }

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        SessionProject sp = new SessionProject();

        switch (action) {
            case "listar":
                List<Usuario> lista = gestionUsuario.listarUsuario();
                request.setAttribute("usuarios", lista);
                request.getRequestDispatcher("usuarios.jsp").forward(request, response);
                break;

            case "registrar":
                Usuario nuevo = new Usuario();
                nuevo.setUsuario_id(request.getParameter("usuario_id"));
                nuevo.setNombre(request.getParameter("nombre"));
                nuevo.setApellido(request.getParameter("apellido"));
                nuevo.setEmail(request.getParameter("email"));
                nuevo.setCelular(request.getParameter("celular"));
                nuevo.setDni(request.getParameter("dni"));
                nuevo.setContrasena_hash(request.getParameter("contrasena"));
                gestionUsuario.crearUsuario(nuevo);
                response.sendRedirect("UsuarioServlet?action=listar");
                break;

            case "actualizar":
                Usuario actualizar = new Usuario();
                actualizar.setUsuario_id(request.getParameter("usuario_id"));
                actualizar.setNombre(request.getParameter("nombre"));
                actualizar.setApellido(request.getParameter("apellido"));
                actualizar.setEmail(request.getParameter("email"));
                actualizar.setCelular(request.getParameter("celular"));
                actualizar.setDni(request.getParameter("dni"));
                actualizar.setContrasena_hash(request.getParameter("contrasena"));
                gestionUsuario.actualizarUsuario(actualizar);
                response.sendRedirect("UsuarioServlet?action=listar");
                break;

            case "eliminar":
                String id = request.getParameter("usuario_id");
                gestionUsuario.eliminarUsuario(id);
                response.sendRedirect("UsuarioServlet?action=listar");
                break;

            case "login":
                String email = request.getParameter("email");
                String clave = request.getParameter("clave");
                Usuario u = gestionUsuario.login(email, clave);
                if (u != null) {
                    sp.saveSessionString(request, Constantes.USERNAME, u.getNombre() + " " + u.getApellido());
                    sp.saveSessionTimeOut(request, 1800);
                    response.sendRedirect("usuarios.jsp");
                } else {
                    response.sendRedirect("login.jsp?error=1");
                }
                break;

            case "logout":
                sp.invalidateSession(request);
                response.sendRedirect("login.jsp");
                break;

            default:
                response.sendRedirect("usuarios.jsp");
                break;
        }
    }
}

