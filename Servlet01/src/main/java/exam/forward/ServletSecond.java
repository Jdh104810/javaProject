package exam.forward;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/refresh02")
public class ServletSecond extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        
        PrintWriter out = response.getWriter();
        out.println("<html>");
        out.println("<head><title>결과 화면</title></head>");
        out.println("<body>");
        out.println("<h2>Refresh 포워딩 결과</h2>");
        out.println("<p>이름 : " + name + "</p>");
        out.println("<p>나이 : " + age + "</p>");
        out.println("</body>");
        out.println("</html>");
    }
}