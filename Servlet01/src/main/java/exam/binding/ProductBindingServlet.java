package exam.binding;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/productBinding")
public class ProductBindingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        
        ArrayList<ProductVo> list = new ArrayList<>();
        list.add(new ProductVo("P001", "자바 프로그래밍", 25000, 10));
        list.add(new ProductVo("P002", "웹 서블릿 & JSP", 30000, 5));
        list.add(new ProductVo("P003", "데이터베이스 개론", 28000, 8));
        
        
        request.setAttribute("productList", list);
        
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("productView");
        dispatcher.forward(request, response);
    }
}