package servlet;

/**
 * AUTOR: GABRIEL QUIJIJE PAZMIÑO
 * FECHA: 06/11/2025
 *
 * DESCRIPCIÓN:
 * La clase Servlet actúa como un controlador básico dentro de la aplicación web.
 * Su función principal es procesar solicitudes HTTP enviadas por el cliente
 * (por ejemplo, desde un navegador) y generar una respuesta dinámica en formato HTML.
 *
 * Este servlet demuestra los siguientes conceptos:
 *
 * - El uso de la anotación @WebServlet para definir la ruta de acceso al servlet.
 * - El manejo del mEtodo doGet() para procesar solicitudes HTTP de tipo GET.
 * - El uso de objetos HttpServletRequest y HttpServletResponse para recibir datos
 *   del cliente y enviar una respuesta al navegador.
 * - La generación dinámica de contenido HTML desde el servidor.
 */

import jakarta.servlet.annotation.WebServlet; // Permite usar la anotación @WebServlet
import jakarta.servlet.http.HttpServlet;      // Clase base para crear Servlets
import jakarta.servlet.http.HttpServletRequest; // Permite recibir datos del cliente
import jakarta.servlet.http.HttpServletResponse; // Permite enviar la respuesta al cliente

import java.io.IOException; // Excepción que se lanza en operaciones de entrada/salida
import java.io.PrintWriter; // Clase para escribir texto en la respuesta

// La anotación @WebServlet indica la URL con la que se puede acceder a este servlet
// En este caso, el servlet será accesible desde la ruta: /holaServlet
@WebServlet("/holaServlet")
public class Servlet extends HttpServlet { // La clase extiende HttpServlet para heredar su comportamiento

    // Sobrescribimos el mEtodo doGet() que se ejecuta cuando el cliente
    // realiza una solicitud HTTP GET (por ejemplo, al ingresar la URL en el navegador)
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        // Indicamos que el tipo de contenido de la respuesta será texto HTML
        resp.setContentType("text/html");

        // Obtenemos un parámetro enviado desde el cliente (por ejemplo: ?nombre=Gabriel)
        String nombre = req.getParameter("nombre");

        // Creamos un objeto PrintWriter para escribir la respuesta hacia el cliente
        PrintWriter out = resp.getWriter();

        // A continuación, se genera la estructura HTML que el servidor enviará al navegador
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Hola, saludando desde el Servlet</h1>");
        out.println("<br>");
        out.println("El nombre del estudiante es " + nombre);
        out.println("</body>");
        out.println("</html>");
    }
}
