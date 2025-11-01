<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Smart ATM - Authentication</title>
    <link href="../css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow">
                    <div class="card-header bg-warning text-dark text-center">
                        <h3>Second Layer Authentication</h3>
                        <p class="mb-0">Choose your preferred method</p>
                    </div>
                    <div class="card-body">
                        <% if (request.getAttribute("error") != null) { %>
                            <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                        <% } %>
                        <% if (request.getAttribute("message") != null) { %>
                            <div class="alert alert-info"><%= request.getAttribute("message") %></div>
                        <% } %>

                        <!-- Bio Auth Forms (to AuthServlet) -->
                        <form method="post" action="../servlet/AuthServlet">
                            <div class="d-grid gap-2 mb-4">
                                <button type="submit" name="authMethod" value="face" class="btn btn-success btn-lg">
                                    <i class="bi bi-camera"></i> Face Recognition
                                </button>
                                <button type="submit" name="authMethod" value="fingerprint" class="btn btn-info btn-lg">
                                    <i class="bi bi-fingerprint"></i> Fingerprint Scan
                                </button>
                            </div>
                        </form>

                        <!-- OTP Send Form (to OTPServlet) -->
                        <form method="post" action="../servlet/OTPServlet">
                            <div class="mb-3">
                                <label class="form-label">Email for OTP</label>
                                <input type="email" class="form-control" name="email" 
                                       value="<%= request.getAttribute("email") != null ? request.getAttribute("email") : "" %>" 
                                       placeholder="your.email@gmail.com" required>
                            </div>
                            <button type="submit" name="otpAction" value="send" class="btn btn-primary btn-lg w-100">
                                <i class="bi bi-envelope"></i> Send OTP to Email
                            </button>
                        </form>

                        <!-- OTP Verify Form (shows after send, to OTPServlet) -->
                        <% if (Boolean.TRUE.equals(request.getAttribute("showOtpForm"))) { %>
                            <hr class="my-4">
                            <h5 class="text-center mb-3">Verify OTP</h5>
                            <form method="post" action="../servlet/OTPServlet">
                                <div class="mb-3">
                                    <label class="form-label">Enter 6-digit OTP</label>
                                    <input type="text" class="form-control" name="otpInput" maxlength="6" 
                                           placeholder="123456" required pattern="\d{6}">
                                </div>
                                <input type="hidden" name="email" value="<%= request.getAttribute("email") != null ? request.getAttribute("email") : "" %>">
                                <button type="submit" name="otpAction" value="verify" class="btn btn-success btn-lg w-100">
                                    <i class="bi bi-check-circle"></i> Verify OTP
                                </button>
                                <div class="text-center mt-2">
                                    <small class="text-muted">Didn't receive? <a href="#" onclick="this.parentElement.parentElement.parentElement.querySelector('form').submit(); return false;">Resend</a></small>
                                </div>
                            </form>
                        <% } %>

                        <div class="text-center mt-4">
                            <a href="login.jsp" class="btn btn-link">← Back to Login</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Placeholder JS for Biometrics (enhance with real libs) -->
    <script>
        // Face Recognition Placeholder: Capture webcam image and submit
        document.querySelector('button[value="face"]').addEventListener('click', function(e) {
            if (confirm('Simulate face capture? (Real: Use getUserMedia + OpenCV.js)')) {
                // Simulate: Create hidden form, send to servlet with dummy data
                console.log('Face auth initiated');
            }
        });

        // Fingerprint Placeholder: Simulate scan
        document.querySelector('button[value="fingerprint"]').addEventListener('click', function(e) {
            if (confirm('Simulate fingerprint scan? (Real: SecuGen SDK integration)')) {
                console.log('FP auth initiated');
            }
        });

        // OTP Input: Auto-focus and numeric only
        const otpInput = document.querySelector('input[name="otpInput"]');
        if (otpInput) {
            otpInput.addEventListener('input', function() {
                this.value = this.value.replace(/\D/g, '');
            });
            otpInput.focus();
        }
    </script>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.7.2/font/bootstrap-icons.css" rel="stylesheet">
    <script src="../js/bootstrap.min.js"></script>
</body>
</html>