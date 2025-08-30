package servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import procesos.GestionProductos;
import modelo.Producto;

@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private GestionProductos gestion = new GestionProductos();

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "listar";

        switch (action) {
            case "crear":
                Producto p = new Producto();
                p.setProducto_id(request.getParameter("producto_id"));
                p.setNombre_producto(request.getParameter("nombre_producto"));
                p.setTipo_producto_id(Integer.parseInt(request.getParameter("tipo_producto_id")));
                p.setDescripcion(request.getParameter("descripcion"));

                String precioStr = request.getParameter("precio_producto");
                double precio = 0;
                try {
                    precio = Double.parseDouble(precioStr);
                } catch (NumberFormatException e) {
                    precio = 0; 
                }
                p.setPrecio_producto(precio);

                p.setStock(Integer.parseInt(request.getParameter("stock")));

                gestion.crearProducto(p);
                response.sendRedirect("productos?action=listar");
                break;

            case "listar":
                List<Producto> lista = gestion.listarProductos();
                request.setAttribute("productos", lista);
                request.getRequestDispatcher("productos.jsp").forward(request, response);
                break;

            case "eliminar":
                String id = request.getParameter("producto_id");
                gestion.eliminarProducto(id);
                response.sendRedirect("productos?action=listar");
                break;
        }
    }
}


