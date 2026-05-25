import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "servlet", value = "/calculate")
public class servlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // Читаємо 4 параметри
            String aStr = request.getParameter("a");
            String bStr = request.getParameter("b");
            String cStr = request.getParameter("c");
            String dStr = request.getParameter("d");

            double a = Double.parseDouble(aStr);
            double b = Double.parseDouble(bStr);
            double c = Double.parseDouble(cStr);
            double d = Double.parseDouble(dStr);

            // Перевірка на математичні помилки (логарифм від від'ємного/нуля та ділення на нуль)
            if (b <= 0) {
                out.println("<h3>Помилка: Параметр 'b' має бути більше 0 для обчислення ln(b)!</h3>");
                out.println("<a href='index.html'>Повернутися</a>");
                return;
            }
            if (c == 0) {
                out.println("<h3>Помилка: Ділення на нуль (c = 0)!</h3>");
                out.println("<a href='index.html'>Повернутися</a>");
                return;
            }

            // Формула
            double y = Math.sqrt(Math.abs(Math.sin(a) - (4 * Math.log(b)) / Math.pow(c, d)));

            // Оновлюємо Cookie для 4 параметрів
            Cookie cookieA = new Cookie("paramA", aStr);
            Cookie cookieB = new Cookie("paramB", bStr);
            Cookie cookieC = new Cookie("paramC", cStr);
            Cookie cookieD = new Cookie("paramD", dStr);

            int twoDays = 2 * 24 * 60 * 60;
            cookieA.setMaxAge(twoDays);
            cookieB.setMaxAge(twoDays);
            cookieC.setMaxAge(twoDays);
            cookieD.setMaxAge(twoDays);

            response.addCookie(cookieA);
            response.addCookie(cookieB);
            response.addCookie(cookieC);
            response.addCookie(cookieD);

            // Результат
            out.println("<html><body>");
            out.println("<h2>Результат обчислення:</h2>");
            out.println("<p>Введені дані: a=" + a + ", b=" + b + ", c=" + c + ", d=" + d + "</p>");
            out.println("<h3>Результат y = <b>" + String.format("%.4f", y) + "</b></h3>");
            out.println("<br><a href='index.jsp'>Повернутися назад (дані збережено у Cookie)</a>");
            out.println("</body></html>");

        } catch (NumberFormatException e) {
            out.println("<h3>Помилка: Невірно введені параметри. Введіть числа!</h3>");
            out.println("<a href='index.html'>Повернутися</a>");
        }
    }
}