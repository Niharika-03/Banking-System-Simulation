package dao;

import java.sql.*;
import model.Account;
import util.DBconnection;

public class AccountDAO {

    // 🔹 INSERT
    public void createAccount(Account acc) {
        try {
            Connection con = DBconnection.getConnection();
            String query = "INSERT INTO accounts(name, balance) VALUES(?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, acc.name);
            ps.setDouble(2, acc.balance);

            ps.executeUpdate();
            System.out.println("Account Created!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 VIEW
    public void getAllAccounts() {
        try {
            Connection con = DBconnection.getConnection();
            String query = "SELECT * FROM accounts";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- ALL ACCOUNTS ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("account_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getDouble("balance")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 UPDATE NAME
    public void updateAccount(int id, String newName) {
        try {
            Connection con = DBconnection.getConnection();
            String query = "UPDATE accounts SET name=? WHERE account_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, newName);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Account Updated!");
            else
                System.out.println("Account not found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 DELETE
    public void deleteAccount(int id) {
        try {
            Connection con = DBconnection.getConnection();
            String query = "DELETE FROM accounts WHERE account_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Account Deleted!");
            else
                System.out.println("Account not found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 DEPOSIT (ADD MONEY)
    public void deposit(int id, double amount) {
        try {
            Connection con = DBconnection.getConnection();
            String query = "UPDATE accounts SET balance = balance + ? WHERE account_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, amount);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Amount Deposited!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 WITHDRAW (SUBTRACT MONEY)
    public void withdraw(int id, double amount) {
        try {
            Connection con = DBconnection.getConnection();

            String check = "SELECT balance FROM accounts WHERE account_id=?";
            PreparedStatement ps1 = con.prepareStatement(check);
            ps1.setInt(1, id);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                double bal = rs.getDouble("balance");

                if (bal >= amount) {
                    String query = "UPDATE accounts SET balance = balance - ? WHERE account_id=?";
                    PreparedStatement ps2 = con.prepareStatement(query);

                    ps2.setDouble(1, amount);
                    ps2.setInt(2, id);

                    ps2.executeUpdate();
                    System.out.println("Amount Withdrawn!");
                } else {
                    System.out.println("Insufficient Balance!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}