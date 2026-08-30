package exam.binding;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/productView")
public class ProductViewServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        @SuppressWarnings("unchecked")
        ArrayList<ProductVo> list = (ArrayList<ProductVo>) request.getAttribute("productList");
        
        PrintWriter out = response.getWriter();
        out.println("<html>");
        out.println("<head><title>상품 정보 목록</title></head>");
        out.println("<body>");
        out.println("<h2>Dispatcher 바인딩 상품 목록</h2>");
        out.println("<table border='1'>");
        out.println("<tr><th>상품번호</th><th>상품명</th><th>가격</th><th>재고</th></tr>");
        
        if(list != null) {
            for(ProductVo p : list) {
                out.println("<tr>");
                out.println("<td>" + p.getId() + "</td>");
                out.println("<td>" + p.getName() + "</td>");
                out.println("<td>" + p.getPrice() + "</td>");
                out.println("<td>" + p.getStock() + "</td>");
                out.println("</tr>");
            }
        }
        
        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
    }
}