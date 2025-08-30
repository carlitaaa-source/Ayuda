package servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import procesos.GestionEntradas;
import modelo.Entrada;


@WebServlet("/entradas")
public class EntradaServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private GestionEntradas gestion = new GestionEntradas();

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "listar";

        switch (action) {
            case "crear":
                Entrada e = new Entrada();
                e.setEntrada_id(request.getParameter("entrada_id"));
                e.setUsuario_id(request.getParameter("usuario_id"));
                e.setFuncion_id(request.getParameter("funcion_id"));

                double precio = 0;
                try {
                    precio = Double.parseDouble(request.getParameter("precio_entrada"));
                } catch (NumberFormatException ex) {
                    precio = 0;
                }
                e.setPrecio_entrada(precio);

                gestion.crearEntrada(e);
                response.sendRedirect("entradas?action=listar");
                break;

            case "listar":
                List<Entrada> lista = gestion.listarEntradas();
                request.setAttribute("entradas", lista);
                request.getRequestDispatcher("entradas.jsp").forward(request, response);
                break;

            case "eliminar":
                String id = request.getParameter("entrada_id");
                gestion.eliminarEntrada(id);
                response.sendRedirect("entradas?action=listar");
                break;
        }
    }
    
}

