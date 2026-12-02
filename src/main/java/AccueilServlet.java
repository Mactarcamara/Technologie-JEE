import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/accueil")
public class AccueilServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dateHeure = now.format(formatter);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='fr'>");
        out.println("<head>");
        out.println("  <meta charset='UTF-8'>");
        out.println("  <title>Accueil - Supdeco</title>");
        out.println("  <style>");
        out.println("    body { font-family: Arial, sans-serif; text-align: center; padding: 50px; background: #f4f4f4; }");
        out.println("    .card { background: white; padding: 40px; border-radius: 10px; display: inline-block; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");
        out.println("    img { width: 150px; margin-bottom: 20px; }");
        out.println("    h1 { color: #2c3e50; }");
        out.println("    p { color: #555; font-size: 1.1em; }");
        out.println("    a { display: inline-block; margin-top: 20px; padding: 10px 20px; background: #2c3e50; color: white; text-decoration: none; border-radius: 5px; }");
        out.println("    a:hover { background: #34495e; }");
        out.println("  </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("  <div class='card'>");
        out.println("    <img src='images/logo-supdeco.png' alt='Logo Supdeco'/>");
        out.println("    <h1>Bienvenue !</h1>");
        out.println("    <p><strong>Nom & Prénom :</strong> GUEYE [Ton Prénom]</p>");
        out.println("    <p><strong>Date & Heure :</strong> " + dateHeure + "</p>");
        out.println("    <a href='accueil'>🔄 Retour à l'accueil</a>");
        out.println("  </div>");
        out.println("</body>");
        out.println("</html>");
    }
}