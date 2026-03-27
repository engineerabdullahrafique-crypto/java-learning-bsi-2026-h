package com.jdbc.task24;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchRecords {

    String url = "jdbc:mysql://localhost:3306/bookstore";
    String user = "root";
    String password = "hello@MYSQL";

    public void fetchRecords() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM books");

            System.out.println("Title\tAuthorName\tCategory");

            while (rs.next()) {
                String bookTitle = rs.getString("title");
                String authorName = rs.getString("author");
                String bookCategory = rs.getString("category");

                System.out.println(bookTitle + "\t" + authorName + "\t" + bookCategory);
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}