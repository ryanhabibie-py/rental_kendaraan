/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author RyanHabibie
 */
public class koneksi {
    
    private static Connection koneksi;
    
        public static Connection getConnection() {
            try {
                String url = "jdbc:mysql://localhost:3306/rental_kendaraan";
                String user = "root";
                String pass = "";
                
                Connection conn = DriverManager.getConnection(url, user, pass);
                return conn;
                
            } catch (Exception e) {
                System.out.println("Koneksi gagal: " + e.getMessage());
                return null;
            }
        }
    
}
