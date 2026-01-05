package com.sania.db;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Dbc {

    public static void main(String[] args) {

        Properties props = new Properties();

        try {
            // 1️⃣ Load db.properties from resources
            InputStream input = Dbc.class
                    .getClassLoader()
                    .getResourceAsStream("db.properties");

            if (input == null) {
                throw new RuntimeException("db.properties file not found");
            }

            props.load(input);

            // 2️⃣ Read values
            String url = props.getProperty("db.url");
            String user = props.getProperty("db.username");
            String password = props.getProperty("db.password");

            // 3️⃣ Establish connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected successfully");

            // 4️⃣ Create statement
            Statement stmt = con.createStatement();

            // 5️⃣ Execute query
            String query = "SELECT * FROM students";
            ResultSet rs = stmt.executeQuery(query);

            // 6️⃣ Process result
            while (rs.next()) {
                int id = rs.getInt(1);
                String name = rs.getString(2);

                System.out.println(id + " " + name);
            }

            // 7️⃣ Close resources
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
