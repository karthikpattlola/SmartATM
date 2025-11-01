package servlet;

import dao.ATMDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String card = req.getParameter("cardNumber");
        String pin = req.getParameter("pin");
        String email = req.getParameter("email");

        try {
            ATMDAO dao = new ATMDAO();
            dao.registerUser(card, pin, email);
            req.setAttribute("message", "Registered! Now login with PIN.");
            req.getRequestDispatcher("/jsp/login.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}