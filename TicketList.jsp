<%@page import="java.util.List"%>
<%@page import="modelo.Ticket"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Listado de Tickets</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body style="background-color: #1c1c1c; color: white;">
<%@ include file="../menu.jsp" %>

<div class="container mt-4">
    <h3>Listado de Tickets</h3>
    <a href="ServletTicket?type=nuevo" class="btn btn-success mb-2">Nuevo Ticket</a>
    <table class="table table-dark table-striped">
        <thead>
            <tr>
                <th>ID</th>
                <th>Cliente</th>
                <th>Fecha Venta</th>
                <th>Total</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<Ticket> listaTickets = (List<Ticket>) request.getAttribute("dataTicket");
            if(listaTickets != null){
                for(Ticket t : listaTickets){
        %>
            <tr>
                <td><%=t.getTicket_id()%></td>
                <td><%=t.getNombreCliente()%></td>
                <td><%=t.getFecha_venta()%></td>
                <td><%=t.getTotal()%></td>
                <td>
                    <a href="ServletTicket?type=info&id=<%=t.getTicket_id()%>" class="btn btn-info btn-sm">Ver</a>
                    <a href="ServletTicket?type=editar&id=<%=t.getTicket_id()%>" class="btn btn-warning btn-sm">Editar</a>
                    <a href="ServletTicket?type=eliminar&id=<%=t.getTicket_id()%>" class="btn btn-danger btn-sm">Eliminar</a>
                </td>
            </tr>
        <%
                }
            }
        %>
        </tbody>
    </table>
</div>
</body>
</html>
