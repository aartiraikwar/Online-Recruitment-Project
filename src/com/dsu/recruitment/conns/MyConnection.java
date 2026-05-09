package com.dsu.recruitment.conns;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyConnection {

    Connection con;

    String url = "jdbc:mysql://localhost:3306/recruitmentdb";
    String user = "root";
    String password = "root";

    public Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, user, password);

        } catch(Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}