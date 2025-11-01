package servlet;

import dao.ATMDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String card = req.getParameter("cardNumber");
        String pin = req.getParameter("pin");

        try {
            ATMDAO dao = new ATMDAO();
            if (!dao.isRegistered(card)) {
                req.setAttribute("message", "Please register first.");
                req.getRequestDispatcher("/jsp/register.jsp").forward(req, resp);
                return;
            }
            if (dao.validatePIN(card, pin)) {
                HttpSession session = req.getSession();
                session.setAttribute("cardNumber", card);
                resp.sendRedirect("/smart-atm/jsp/auth.jsp");
            } else {
                req.setAttribute("error", "Invalid PIN");
                req.getRequestDispatcher("/jsp/login.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}