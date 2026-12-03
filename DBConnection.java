package com.atm;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getCon() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url  = System.getenv().getOrDefault("DB_URL",  "jdbc:mysql://localhost:3306/atm_db");
            String user = System.getenv().getOrDefault("DB_USER", "root");
            String pass = System.getenv().getOrDefault("DB_PASS", "");
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}