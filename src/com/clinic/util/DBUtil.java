package com.clinic.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getConnection() {
        Connection con = null;
        try {
            
            Class.forName("oracle.jdbc.driver.OracleDriver");

           
            String url = "jdbc:oracle:thin:@localhost:1521:xe";
            String user = "sham";
            String password = "150505";

            con = DriverManager.getConnection(url, user, password);

           

        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
