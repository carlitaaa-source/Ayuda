package dao;

import interfaces.*;

public abstract class DAOFactory {

    public static final int MYSQL = 1;

    public abstract IntUsuarios getUsuario();
    public abstract IntPeliculas getPeliculas();
    public abstract IntFunciones getFunciones();
    public abstract IntEntradas getEntradas();
    public abstract IntProductos getProductos();
    public abstract IntTickets getTickets();
    public abstract IntTicketDetalle getTicketDetalle();

    public static DAOFactory getDAOFactory(int tipo) {
        switch (tipo) {
            case MYSQL: return new MysqlDAOFactory();
            default: return null;
        }
    }
}
