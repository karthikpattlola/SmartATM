package dao;

import util.DBConnection;
import java.sql.*;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class ATMDAO {
    // User ops
    public boolean isRegistered(String cardNumber) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT registered FROM Users WHERE card_number = ?");
        ps.setString(1, cardNumber);
        ResultSet rs = ps.executeQuery();
        boolean registered = rs.next() && rs.getInt("registered") == 1;
        conn.close();
        return registered;
    }

    public void registerUser(String cardNumber, String pin, String email) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("INSERT INTO Users (card_number, pin, email, registered) VALUES (?, ?, ?, 1)");
        ps.setString(1, cardNumber);
        ps.setString(2, pin);
        ps.setString(3, email);
        ps.executeUpdate();
        // Create account
        ps = conn.prepareStatement("INSERT INTO Accounts (account_id, card_number, balance) VALUES (?, ?, 1000.00)");
        ps.setString(1, "ACC" + cardNumber);
        ps.setString(2, cardNumber);
        ps.executeUpdate();
        conn.close();
    }

    public boolean validatePIN(String cardNumber, String pin) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT pin FROM Users WHERE card_number = ?");
        ps.setString(1, cardNumber);
        ResultSet rs = ps.executeQuery();
        boolean valid = rs.next() && rs.getString("pin").equals(pin);
        conn.close();
        return valid;
    }

    // Biometrics (placeholders: store as BLOB)
    public void storeFaceData(String cardNumber, byte[] faceData) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("UPDATE Users SET face_data = ? WHERE card_number = ?");
        ps.setBytes(1, faceData);
        ps.setString(2, cardNumber);
        ps.executeUpdate();
        conn.close();
    }

    public void storeFingerprintData(String cardNumber, byte[] fpData) throws SQLException {
        // Similar to face
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("UPDATE Users SET fingerprint_data = ? WHERE card_number = ?");
        ps.setBytes(1, fpData);
        ps.setString(2, cardNumber);
        ps.executeUpdate();
        conn.close();
    }

    // ATM functions
    public double getBalance(String cardNumber) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT balance FROM Accounts WHERE card_number = ?");
        ps.setString(1, cardNumber);
        ResultSet rs = ps.executeQuery();
        double balance = rs.next() ? rs.getDouble("balance") : 0;
        conn.close();
        return balance;
    }

    public void withdraw(String cardNumber, double amount) throws SQLException {
        Connection conn = DBConnection.getConnection();
        conn.setAutoCommit(false);
        try {
            // Update balance
            PreparedStatement ps = conn.prepareStatement("UPDATE Accounts SET balance = balance - ? WHERE card_number = ?");
            ps.setDouble(1, amount);
            ps.setString(2, cardNumber);
            ps.executeUpdate();
            // Log tx
            ps = conn.prepareStatement("INSERT INTO Transactions (card_number, type, amount) VALUES (?, 'WITHDRAW', ?)");
            ps.setString(1, cardNumber);
            ps.setDouble(2, amount);
            ps.executeUpdate();
            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }

    public void deposit(String cardNumber, double amount) throws SQLException {
        // Similar to withdraw, but +amount and 'DEPOSIT'
        Connection conn = DBConnection.getConnection();
        conn.setAutoCommit(false);
        try {
            PreparedStatement ps = conn.prepareStatement("UPDATE Accounts SET balance = balance + ? WHERE card_number = ?");
            ps.setDouble(1, amount);
            ps.setString(2, cardNumber);
            ps.executeUpdate();
            ps = conn.prepareStatement("INSERT INTO Transactions (card_number, type, amount) VALUES (?, 'DEPOSIT', ?)");
            ps.setString(1, cardNumber);
            ps.setDouble(2, amount);
            ps.executeUpdate();
            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }

    public void transfer(String fromCard, String toCard, double amount) throws SQLException {
        // Withdraw from fromCard, deposit to toCard
        withdraw(fromCard, amount);
        deposit(toCard, amount);  // Assume toCard exists
    }

    public List<String> getMiniStatement(String cardNumber) throws SQLException {
        List<String> txs = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT type, amount, tx_date FROM Transactions WHERE card_number = ? ORDER BY tx_date DESC FETCH FIRST 5 ROWS ONLY");
        ps.setString(1, cardNumber);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            txs.add(rs.getString("type") + ": $" + rs.getDouble("amount") + " on " + rs.getDate("tx_date"));
        }
        conn.close();
        return txs;
    }
}