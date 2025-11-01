<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Smart ATM Dashboard</title>
    <link rel="stylesheet" href="../css/bootstrap.min.css">
</head>
<body class="bg-primary">
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-10">
                <div class="card">
                    <div class="card-header text-center bg-success text-white"><h2>Welcome to Smart ATM</h2></div>
                    <div class="card-body">
                        <% if (request.getAttribute("balance") != null) { %>
                            <div class="alert alert-success">Balance: $<%= request.getAttribute("balance") %></div>
                        <% } %>
                        <% if (request.getAttribute("message") != null) { %>
                            <div class="alert alert-info"><%= request.getAttribute("message") %></div>
                        <% } %>
                        <% if (request.getAttribute("error") != null) { %>
                            <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                        <% } %>
                        
                        <div class="row">
                            <div class="col-md-4">
                                <form method="post" action="../servlet/ATMServlet">
                                    <button type="submit" name="action" value="balance" class="btn btn-outline-primary btn-lg btn-block mb-2">Check Balance</button>
                                </form>
                            </div>
                            <div class="col-md-4">
                                <form method="post" action="../servlet/ATMServlet">
                                    <input type="number" name="amount" class="form-control mb-2" placeholder="Amount" required>
                                    <button type="submit" name="action" value="withdraw" class="btn btn-danger btn-block">Withdraw</button>
                                </form>
                            </div>
                            <div class="col-md-4">
                                <form method="post" action="../servlet/ATMServlet">
                                    <input type="number" name="amount" class="form-control mb-2" placeholder="Amount" required>
                                    <button type="submit" name="action" value="deposit" class="btn btn-success btn-block">Deposit</button>
                                </form>
                            </div>
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-4">
                                <form method="post" action="../servlet/ATMServlet">
                                    <input type="text" name="toCard" class="form-control mb-2" placeholder="To Card" required>
                                    <input type="number" name="amount" class="form-control mb-2" placeholder="Amount" required>
                                    <button type="submit" name="action" value="transfer" class="btn btn-warning btn-block">Transfer</button>
                                </form>
                            </div>
                            <div class="col-md-4">
                                <form method="post" action="../servlet/ATMServlet">
                                    <button type="submit" name="action" value="statement" class="btn btn-info btn-lg btn-block">Mini Statement</button>
                                </form>
                                <% if (request.getAttribute("transactions") != null) { 
                                    List<String> txs = (List<String>) request.getAttribute("transactions");
                                    out.print("<ul class='list-group mt-2'>");
                                    for (String tx : txs) { out.print("<li class='list-group-item'>" + tx + "</li>"); }
                                    out.print("</ul>");
                                } %>
                            </div>
                            <div class="col-md-4">
                                <form method="post" action="../servlet/ATMServlet">
                                    <input type="password" name="newPin" class="form-control mb-2" placeholder="New PIN" maxlength="4" required>
                                    <button type="submit" name="action" value="pinchange" class="btn btn-secondary btn-block">Change PIN</button>
                                </form>
                            </div>
                        </div>
                        <div class="text-center mt-4">
                            <a href="../jsp/logout.jsp" class="btn btn-dark btn-lg">Logout</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <script src="../js/bootstrap.min.js"></script>
</body>
</html>