package servlet;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.DAOFactory;
import interfaces.IntFunciones;
import modelo.Funcion;

@WebServlet("/FuncionServlet")
public class FuncionServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private IntFunciones gestionFuncion;

    @Override
    public void init() throws ServletException {
        gestionFuncion = DAOFactory.getDAOFactory(DAOFactory.MYSQL).getFunciones();
    }

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action) {
            case "listar":
                List<Funcion> lista = gestionFuncion.listarFunciones();
                request.setAttribute("funciones", lista);
                request.getRequestDispatcher("funciones.jsp").forward(request, response);
                break;

            case "registrar":
                Funcion nueva = new Funcion();
                nueva.setFuncion_id(request.getParameter("funcion_id"));
                nueva.setPelicula_id(request.getParameter("pelicula_id"));
                nueva.setSala_id(request.getParameter("sala_id"));
                nueva.setFecha_hora(Timestamp.valueOf(request.getParameter("fecha_hora")));
                nueva.setAsientos_disponibles(Integer.parseInt(request.getParameter("asientos_disponibles")));
                gestionFuncion.crearFuncion(nueva);
                response.sendRedirect("FuncionServlet?action=listar");
                break;

            case "actualizar":
                Funcion actualizar = new Funcion();
                actualizar.setFuncion_id(request.getParameter("funcion_id"));
                actualizar.setPelicula_id(request.getParameter("pelicula_id"));
                actualizar.setSala_id(request.getParameter("sala_id"));
                actualizar.setFecha_hora(Timestamp.valueOf(request.getParameter("fecha_hora")));
                actualizar.setAsientos_disponibles(Integer.parseInt(request.getParameter("asientos_disponibles")));
                gestionFuncion.actualizarFuncion(actualizar);
                response.sendRedirect("FuncionServlet?action=listar");
                break;

            case "eliminar":
                String id = request.getParameter("funcion_id");
                gestionFuncion.eliminarFuncion(id);
                response.sendRedirect("FuncionServlet?action=listar");
                break;

            case "buscar":
                String peliculaId = request.getParameter("pelicula_id");
                List<Funcion> busqueda = gestionFuncion.buscarFuncionesPorPelicula(peliculaId);
                request.setAttribute("funciones", busqueda);
                request.getRequestDispatcher("funciones.jsp").forward(request, response);
                break;

            default:
                response.sendRedirect("funciones.jsp");
                break;
        }
    }
}
