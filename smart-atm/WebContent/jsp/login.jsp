<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Smart ATM Login</title>
    <link rel="stylesheet" href="../css/bootstrap.min.css">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header text-center"><h3>ATM Login</h3></div>
                    <div class="card-body">
                        <% if (request.getAttribute("error") != null) { %>
                            <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                        <% } %>
                        <form method="post" action="../servlet/LoginServlet">
                            <div class="form-group mb-3">
                                <label>Card Number</label>
                                <input type="text" class="form-control" name="cardNumber" required>
                            </div>
                            <div class="form-group mb-3">
                                <label>PIN</label>
                                <input type="password" class="form-control" name="pin" maxlength="4" required>
                            </div>
                            <button type="submit" class="btn btn-primary btn-block">Login</button>
                        </form>
                        <% if (request.getAttribute("message") != null) { %>
                            <div class="alert alert-info mt-3"><%= request.getAttribute("message") %></div>
                            <a href="register.jsp" class="btn btn-link">Register Now</a>
                        <% } %>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <script src="../js/bootstrap.min.js"></script>
</body>
</html>