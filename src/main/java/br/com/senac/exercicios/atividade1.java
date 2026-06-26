package br.com.senac.exercicios;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

@WebServlet("/info")
public class atividade1 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");


        PrintWriter out = resp.getWriter();

        out.println("<html>");
        out.println("<head><title>Informações do Servidor</title></head>");
        out.println("<body>");

        out.println("<h1>Desenvolvimento Web com Java</h1>");
        out.println("<p>Data de hoje: " + LocalDate.now() + "</p>");
        out.println("<p>Versão do Java: " + System.getProperty("java.version") + "</p>");

        out.println("</body>");
        out.println("</html>");

    }
}
