package com.isi.metier.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class PGSQLConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/base_soap";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Eraclick";

    public static Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
