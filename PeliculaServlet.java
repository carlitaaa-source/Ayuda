package servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.DAOFactory;
import interfaces.IntPeliculas;
import modelo.Pelicula;

@WebServlet("/PeliculaServlet")
public class PeliculaServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private IntPeliculas gestionPelicula;

    @Override
    public void init() throws ServletException {
        gestionPelicula = DAOFactory.getDAOFactory(DAOFactory.MYSQL).getPeliculas();
    }

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action) {
            case "listar":
                List<Pelicula> lista = gestionPelicula.listarPeliculas();
                request.setAttribute("peliculas", lista);
                request.getRequestDispatcher("peliculas.jsp").forward(request, response);
                break;

            case "registrar":
                Pelicula nueva = new Pelicula();
                nueva.setPelicula_id(request.getParameter("pelicula_id"));
                nueva.setTitulo(request.getParameter("titulo"));
                nueva.setClasificacion_id(Integer.parseInt(request.getParameter("clasificacion_id")));
                nueva.setGenero_id(Integer.parseInt(request.getParameter("genero_id")));
                nueva.setDuracion(request.getParameter("duracion"));
                nueva.setIdioma(request.getParameter("idioma"));
                gestionPelicula.crearPelicula(nueva);
                response.sendRedirect("PeliculaServlet?action=listar");
                break;

            case "actualizar":
                Pelicula actualizar = new Pelicula();
                actualizar.setPelicula_id(request.getParameter("pelicula_id"));
                actualizar.setTitulo(request.getParameter("titulo"));
                actualizar.setClasificacion_id(Integer.parseInt(request.getParameter("clasificacion_id")));
                actualizar.setGenero_id(Integer.parseInt(request.getParameter("genero_id")));
                actualizar.setDuracion(request.getParameter("duracion"));
                actualizar.setIdioma(request.getParameter("idioma"));
                gestionPelicula.actualizarPelicula(actualizar);
                response.sendRedirect("PeliculaServlet?action=listar");
                break;

            case "eliminar":
                String id = request.getParameter("pelicula_id");
                gestionPelicula.eliminarPelicula(id);
                response.sendRedirect("PeliculaServlet?action=listar");
                break;

            default:
                response.sendRedirect("peliculas.jsp");
                break;
        }
    }
}
