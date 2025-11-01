package servlet;

import dao.ATMDAO;
import util.EmailUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.security.SecureRandom;
import java.sql.SQLException;

public class AuthServlet extends HttpServlet {
    private SecureRandom random = new SecureRandom();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String method = req.getParameter("authMethod");
        String card = (String) req.getSession().getAttribute("cardNumber");

        try {
            ATMDAO dao = new ATMDAO();
            if ("face".equals(method)) {
                // Placeholder: Capture via JS/OpenCV, serialize Mat to byte[]
                // byte[] faceData = captureFace(req);  // Implement with OpenCV Webcam
                // dao.storeFaceData(card, faceData);
                // Validate: Compare with DB (use OpenCV FaceRecognizer)
                boolean valid = true;  // Simulate
                if (valid) resp.sendRedirect("/smart-atm/jsp/atm.jsp");
                else req.setAttribute("error", "Face mismatch"); 
            } else if ("fingerprint".equals(method)) {
                // Placeholder: Use SecuGen SDK
                // byte[] fpData = captureFP();  // FDxDriver.capture()
                // dao.storeFingerprintData(card, fpData);
                // Validate: SDK 1:1 match
                boolean valid = true;  // Simulate
                if (valid) resp.sendRedirect("/smart-atm/jsp/atm.jsp");
                else req.setAttribute("error", "FP mismatch");
            } else if ("otp".equals(method)) {
                String email = req.getParameter("email");  // From user
                int otp = 100000 + random.nextInt(900000);  // 6-digit
                req.getSession().setAttribute("otp", otp);
                EmailUtil.sendOTP(email, String.valueOf(otp));
                req.setAttribute("message", "OTP sent! Enter below.");
                req.getRequestDispatcher("/jsp/auth.jsp").forward(req, resp);
                return;
            }
            if (!"otp".equals(method)) req.getRequestDispatcher("/jsp/auth.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // OTP validate (add separate doPost for OTP form)
    // In doPost: if (Integer.parseInt(req.getParameter("otp")) == (int) session.getAttribute("otp")) { redirect to atm }
}