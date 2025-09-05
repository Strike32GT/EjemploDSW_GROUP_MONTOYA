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

@WebServlet("/producto")
public class ProductoServlet extends HttpServlet {
    private static final String URL="jdbc:mysql://localhost:3306/SupermercadoDB";
    private static final String USER="root";
    private static final String PASS="";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try(Connection conn= DriverManager.getConnection(URL,USER,PASS);
                PreparedStatement stmt=conn.prepareStatement("SELECT * FROM Producto");
                ResultSet rs=stmt.executeQuery()){

                out.println("<html><head><title>Lista de Productos</title></head><body>");
                out.println("<h2>Productos disponibles</h2>");
                out.println("<table border='1' cellpadding='8'>");
                out.println("<tr><th>ID</th><th>Nombre</th><th>Precio</th><th>Stock</th><th>Acción</th></tr>");

                while(rs.next()){
                    String id = rs.getString("idProducto");
                    String nombre = rs.getString("nombre");
                    double precio = rs.getDouble("precio");
                    int stock = rs.getInt("stock");

                    out.println("<tr>");
                    out.println("<td>"+id+"</td>");
                    out.println("<td>"+nombre+"</td>");
                    out.println("<td>"+precio+"</td>");
                    out.println("<td>"+stock+"</td>");
                    out.println("<td><a href='carrito?action=add&id="+id+"&nombre="+nombre+"&precio="+precio+"'>Agregar</a></td>");
                    out.println("</tr>");
                }

                out.println("</table>");
                out.println("<br><a href='index.html'>Inicio</a>");
                out.println("<br><a href='carrito'>Ver Carrito</a>");
                out.println("</body></html>");
            }
        } catch (Exception e) {
            out.println("<p>Error: "+e.getMessage()+"</p>");
            e.printStackTrace(out);
        }
    }
}
