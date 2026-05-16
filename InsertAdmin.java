/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clubconnect.InsertAdmin;


import DBConnection.DBConn;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.security.MessageDigest;

public class InsertAdmin {
    public static void main(String[] args) {
        String email = "admin@gmail.com";
        String plainPassword = "Admin123";
        String role = "admin";

        try (Connection conn = DBConn.getConnection()) {
            // Hash password using SHA-256
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(plainPassword.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashedBytes) {
                sb.append(String.format("%02x", b));
            }
            String hashedPassword = sb.toString();

            // Insert admin into DB
            String sql = "INSERT INTO users (email, password, role) VALUES (?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, email);
            pst.setString(2, hashedPassword);
            pst.setString(3, role);
            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("Admin user inserted successfully!");
            } else {
                System.out.println("Failed to insert admin user.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
}
