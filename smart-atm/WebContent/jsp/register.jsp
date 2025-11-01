<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Biometric Auth</title>
    <link rel="stylesheet" href="../css/bootstrap.min.css">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header text-center"><h3>Choose Auth Method</h3></div>
                    <div class="card-body">
                        <% if (request.getAttribute("error") != null) { %>
                            <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                        <% } %>
                        <form method="post" action="../servlet/AuthServlet">
                            <div class="form-group mb-3">
                                <label>Email (for OTP)</label>
                                <input type="email" class="form-control" name="email" required>
                            </div>
                            <button type="submit" name="authMethod" value="face" class="btn btn-success btn-block mb-2">Face Recognition</button>
                            <button type="submit" name="authMethod" value="fingerprint" class="btn btn-warning btn-block mb-2">Fingerprint</button>
                            <button type="submit" name="authMethod" value="otp" class="btn btn-info btn-block mb-2">Send OTP</button>
                        </form>
                        <% if (request.getAttribute("message") != null) { %>  <!-- For OTP input -->
                            <form method="post" action="../servlet/AuthServlet">
                                <div class="form-group mb-3">
                                    <label>Enter OTP</label>
                                    <input type="text" class="form-control" name="otp" required>
                                </div>
                                <button type="submit" class="btn btn-primary btn-block">Verify</button>
                            </form>
                        <% } %>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- Placeholder JS for capture (add OpenCV.js or SecuGen WebAPI for real) -->
    <script>
        // Example: For face, use getUserMedia() to capture, send via FormData
    </script>
    <script src="../js/bootstrap.min.js"></script>
</body>
</html>