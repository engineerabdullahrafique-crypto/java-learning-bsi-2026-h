    package utils;

    import java.sql.Connection;
    import java.sql.DriverManager;
    import java.sql.SQLException;

    public class DatabaseConnection {
        private String url = "jdbc:mysql://localhost:3306/jdbctask3";
        private String username = "root";
        private String password = "hello@MYSQL";

        public Connection getConnection() {
            Connection con = null;
            try {
                con = DriverManager.getConnection(url, username, password);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return con;
        }
    }
