package br.com.senac.exercicios;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/saudacao")
public class atividade2 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("nome");

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html><body>");

        if (name == null || name.trim().isEmpty()) {
            name = "visitante";
            out.println("<h2>Olá, " + name + "! Seja bem-vindo.</h2>");
        }
        else if (name.length() < 2) {
            out.println("<h2 style='color:red;'>Erro: nome deve ter ao menos 2 caracteres.</h2>");
        }
        else {
            out.println("<h2>Olá, " + name + "! Seja bem-vinda(o).</h2>");
        }
        out.println("</body></html>");
    }
}
