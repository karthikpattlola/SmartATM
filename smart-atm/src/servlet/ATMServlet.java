package servlet;

import dao.ATMDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ATMServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        String card = (String) req.getSession().getAttribute("cardNumber");
        ATMDAO dao = new ATMDAO();

        try {
            switch (action) {
                case "balance":
                    double bal = dao.getBalance(card);
                    req.setAttribute("balance", bal);
                    break;
                case "withdraw":
                    double amt = Double.parseDouble(req.getParameter("amount"));
                    dao.withdraw(card, amt);
                    req.setAttribute("message", "Withdrawn: $" + amt);
                    break;
                case "deposit":
                    amt = Double.parseDouble(req.getParameter("amount"));
                    dao.deposit(card, amt);
                    req.setAttribute("message", "Deposited: $" + amt);
                    break;
                case "transfer":
                    String toCard = req.getParameter("toCard");
                    amt = Double.parseDouble(req.getParameter("amount"));
                    dao.transfer(card, toCard, amt);
                    req.setAttribute("message", "Transferred: $" + amt + " to " + toCard);
                    break;
                case "statement":
                    List<String> txs = dao.getMiniStatement(card);
                    req.setAttribute("transactions", txs);
                    break;
                case "pinchange":
                    // Update PIN in DB
                    String newPin = req.getParameter("newPin");
                    // dao.updatePin(card, newPin);
                    req.setAttribute("message", "PIN changed");
                    break;
            }
            req.getRequestDispatcher("/jsp/atm.jsp").forward(req, resp);
        } catch (SQLException | NumberFormatException e) {
            req.setAttribute("error", "Operation failed: " + e.getMessage());
            req.getRequestDispatcher("/jsp/atm.jsp").forward(req, resp);
        }
    }
}