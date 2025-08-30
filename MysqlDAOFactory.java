package dao;

import interfaces.*;
import procesos.*;

public class MysqlDAOFactory extends DAOFactory {

    @Override
    public IntUsuarios getUsuario() {
        return new GestionUsuario();
    }

    @Override
    public IntPeliculas getPeliculas() {
        return new GestionPeliculas();
    }

    @Override
    public IntFunciones getFunciones() {
        return new GestionFunciones();
    }

    @Override
    public IntEntradas getEntradas() {
        return new GestionEntradas();
    }

    @Override
    public IntProductos getProductos() {
        return new GestionProductos();
    }

    @Override
    public IntTickets getTickets() {
        return new GestionTickets();
    }

    @Override
    public IntTicketDetalle getTicketDetalle() {
        return new GestionTicketDetalle();
    }
}

