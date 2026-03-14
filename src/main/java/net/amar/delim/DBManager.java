package net.amar.delim;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBManager {

    private static final Connection connection = Delim.getConnection();

    public static void initUsersDB() throws SQLException {

        final String sql = """
                CREATE TABLE IF NOT EXISTS users (
                id TEXT NOT NULL,
                time TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
                """;

        Statement stmt = connection.createStatement();
        stmt.execute(sql);
        stmt.close();
    }

    public static void insertIntoUsers(String id) throws SQLException{

        final String sql = """
                INSERT INTO users (id) VALUES (?);
                """;

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, id);
        ps.execute();
        ps.close();
    }

    public static boolean deleteUser(String id) throws SQLException {

        final String sql = """
                DELETE FROM users
                WHERE id = ?
                """;
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, id);
        boolean b = ps.execute();
        ps.close();
        return b;
    }

    public static List<String> getUsers() throws SQLException{

        final String sql = """
                SELECT id FROM users
                """;

        List<String> uIds = new ArrayList<>();
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            uIds.add(rs.getString("id"));
        }
        ps.close();
        return uIds;
    }
}
