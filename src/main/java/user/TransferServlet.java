package user;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/user/TransferServlet")
public class TransferServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        String contextPath = request.getContextPath();

        if ("jsp_forward".equals(action)) {
            // result.jsp へフォワード
            RequestDispatcher dispatcher = request.getRequestDispatcher("/user/result.jsp");
            dispatcher.forward(request, response);

        } else if ("jsp_redirect".equals(action)) {
            // result.jsp へリダイレクト
            response.sendRedirect(contextPath + "/user/result.jsp");

        } else if ("servlet_forward".equals(action)) {
            // UserAddServlet へフォワード
            RequestDispatcher dispatcher = request.getRequestDispatcher("/user/UserAddServlet");
            dispatcher.forward(request, response);

        } else if ("servlet_redirect".equals(action)) {
            // UserAddServlet へリダイレクト
            response.sendRedirect(contextPath + "/user/UserAddServlet");
        }
    }
}