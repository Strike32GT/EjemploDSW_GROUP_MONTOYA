package com.example.ejemplo_teo_expo1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.*;

@WebServlet("/carrito")
public class CarritoServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        List<Map<String,Object>> carrito = (List<Map<String,Object>>) session.getAttribute("carrito");
        if(carrito == null){
            carrito = new ArrayList<>();
            session.setAttribute("carrito", carrito);
        }

        String action = request.getParameter("action");

        if("add".equals(action)){
            String id = request.getParameter("id");
            String nombre = request.getParameter("nombre");
            double precio = Double.parseDouble(request.getParameter("precio"));

            Map<String,Object> item = new HashMap<>();
            item.put("id", id);
            item.put("nombre", nombre);
            item.put("precio", precio);
            carrito.add(item);
        }
        else if("remove".equals(action)){
            String id = request.getParameter("id");
            carrito.removeIf(item -> item.get("id").equals(id));
        }

        out.println("<html><head><title>Carrito de Compras</title></head><body>");
        out.println("<h2>Carrito de Compras</h2>");
        if(carrito.isEmpty()){
            out.println("<p>No hay productos en el carrito</p>");
        } else {
            double total = 0;
            out.println("<table border='1' cellpadding='8'>");
            out.println("<tr><th>ID</th><th>Nombre</th><th>Precio</th><th>Acción</th></tr>");
            for(Map<String,Object> item : carrito){
                out.println("<tr>");
                out.println("<td>"+item.get("id")+"</td>");
                out.println("<td>"+item.get("nombre")+"</td>");
                out.println("<td>"+item.get("precio")+"</td>");
                out.println("<td><a href='carrito?action=remove&id="+item.get("id")+"'>Eliminar</a></td>");
                out.println("</tr>");
                total += (double)item.get("precio");
            }
            out.println("</table>");
            out.println("<h3>Total: S/ "+total+"</h3>");
        }
        out.println("<br><a href='producto'>Seguir comprando</a>");
        out.println("<br><a href='index.html'>Inicio</a>");
        out.println("</body></html>");
    }
}
