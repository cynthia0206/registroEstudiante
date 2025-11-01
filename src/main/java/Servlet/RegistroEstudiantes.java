package Servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.Period;

@WebServlet("/RegistroEstudiante")
public class RegistroEstudiantes extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String cedula = req.getParameter("cedula");
        String carrera = req.getParameter("carrera");
        String fechaNacimientoStr = req.getParameter("fechaNacimiento");

        // Validar cédula debe tener exactamente 10 dígitos
        boolean cedulaValida = cedula != null && cedula.matches("\\d{10}");

        // Calcular edad
        LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr);
        LocalDate hoy = LocalDate.now();
        Period edad = Period.between(fechaNacimiento, hoy);


        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Resultado del Registro</title></head>");
        out.println("<body>");
        out.println("<h1>Resultado del Registro</h1>");

        if (cedulaValida) {
            out.println("<p><strong>Nombre completo:</strong> " + nombre + " " + apellido + "</p>");
            out.println("<p><strong>Cédula:</strong> " + cedula + " </p>");
            out.println("<p><strong>Carrera:</strong> " + carrera + "</p>");
            out.println("<p><strong>Fecha de nacimiento:</strong> " + fechaNacimiento + "</p>");
            out.println("<p><strong>Edad:</strong> " + edad.getYears() + " años, "
                    + edad.getMonths() + " meses y "
                    + edad.getDays() + " días.</p>");
        } else {
            out.println("<h2 style='color:red;'>Número de cédula inválido. Debe contener 10 dígitos.</h2>");
        }

        out.println("</body>");
        out.println("</html>");
    }
}