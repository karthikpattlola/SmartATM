package servlet;

import dao.ATMDAO;
import util.EmailUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.security.SecureRandom;
import java.sql.SQLException;

public class OTPServlet extends HttpServlet {
    private SecureRandom random = new SecureRandom();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("otpAction");  // "send" or "verify"
        String card = (String) req.getSession().getAttribute("cardNumber");
        String email = req.getParameter("email");

        try {
            ATMDAO dao = new ATMDAO();  // Not strictly needed for OTP, but for session check
            if (card == null) {
                req.setAttribute("error", "Session expired. Please login again.");
                req.getRequestDispatcher("/jsp/login.jsp").forward(req, resp);
                return;
            }

            if ("send".equals(action)) {
                // Generate and send OTP
                int otp = 100000 + random.nextInt(900000);  // 6-digit random
                req.getSession().setAttribute("pendingOtp", otp);
                req.getSession().setAttribute("otpEmail", email);  // Store for verification
                EmailUtil.sendOTP(email, String.valueOf(otp));
                req.setAttribute("showOtpForm", true);
                req.setAttribute("message", "OTP sent to " + email + "! Enter below.");
                req.getRequestDispatcher("/jsp/auth.jsp").forward(req, resp);
                return;
            } else if ("verify".equals(action)) {
                // Validate entered OTP
                String enteredOtp = req.getParameter("otpInput");
                Integer storedOtp = (Integer) req.getSession().getAttribute("pendingOtp");
                String storedEmail = (String) req.getSession().getAttribute("otpEmail");

                if (storedOtp != null && storedOtp.toString().equals(enteredOtp)) {
                    // Success: Clear session attrs, proceed to ATM
                    req.getSession().removeAttribute("pendingOtp");
                    req.getSession().removeAttribute("otpEmail");
                    resp.sendRedirect("/smart-atm/jsp/atm.jsp");
                } else {
                    req.setAttribute("error", "Invalid OTP. Try again.");
                    req.setAttribute("showOtpForm", true);
                    req.setAttribute("email", storedEmail);  // Pre-fill email
                    req.getRequestDispatcher("/jsp/auth.jsp").forward(req, resp);
                }
                return;
            }
        } catch (Exception e) {
            req.setAttribute("error", "OTP process failed: " + e.getMessage());
            req.getRequestDispatcher("/jsp/auth.jsp").forward(req, resp);
        }
    }
}