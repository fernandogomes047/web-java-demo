// exemplo soma http://localhost:8080/java-web-demo/calculadora?n1=10&n2=5&operacao=soma
// exemplo divisão http://localhost:8080/java-web-demo/calculadora?n1=10&n2=0&operacao=divisao

package br.com.senac.exercicios;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/calculadora")
public class atividade3 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html><body>");

        try {
            // pegar parâmetros
            String n1Str = req.getParameter("n1");
            String n2Str = req.getParameter("n2");
            String operacao = req.getParameter("operacao");

            // converter para double
            double n1 = Double.parseDouble(n1Str);
            double n2 = Double.parseDouble(n2Str);

            double resultado = 0;

            // switch para escolher operação
            switch (operacao) {

                case "soma":
                    resultado = n1 + n2;
                    out.println("<h2>Resultado: " + resultado + "</h2>");
                    break;

                case "subtracao":
                    resultado = n1 - n2;
                    out.println("<h2>Resultado: " + resultado + "</h2>");
                    break;

                case "multiplicacao":
                    resultado = n1 * n2;
                    out.println("<h2>Resultado: " + resultado + "</h2>");
                    break;

                case "divisao":
                    // tratar divisão por zero
                    if (n2 == 0) {
                        out.println("<h2 style='color:red;'>Erro: não é possível dividir por zero.</h2>");
                    } else {
                        resultado = n1 / n2;
                        out.println("<h2>Resultado: " + resultado + "</h2>");
                    }
                    break;

                default:
                    out.println("<h2 style='color:red;'>Operação inválida.</h2>");
            }

        } catch (NumberFormatException e) {
            out.println("<h2 style='color:red;'>Erro: valores inválidos.</h2>");
        }

        out.println("</body></html>");
    }
}