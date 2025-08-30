<%@page import="modelo.Ticket"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    Ticket ticket = (Ticket) request.getAttribute("ticketData");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Información Ticket</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body style="background-color: #1c1c1c; color: white;">
<%@ include file="../menu.jsp" %>

<div class="container mt-4">
    <h3>Detalle del Ticket</h3>
    <div class="mb-2">
        <label>ID:</label> <input type="text" class="form-control" value="<%=ticket != null ? ticket.getTicket_id() : ""%>" disabled>
    </div>
    <div class="mb-2">
        <label>Cliente:</label> <input type="text" class="form-control" value="<%=ticket != null ? ticket.getNombreCliente() : ""%>" disabled>
    </div>
    <div class="mb-2">
        <label>Fecha Venta:</label> <input type="text" class="form-control" value="<%=ticket != null ? ticket.getFecha_venta() : ""%>" disabled>
    </div>
    <div class="mb-2">
        <label>Total:</label> <input type="text" class="form-control" value="<%=ticket != null ? ticket.getTotal() : ""%>" disabled>
    </div>
    <a href="ServletTicket?type=listar" class="btn btn-primary">Regresar</a>
</div>
</body>
</html>
