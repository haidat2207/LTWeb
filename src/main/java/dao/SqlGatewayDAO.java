package dao;

import util.DBUtil;
import util.SQLUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SqlGatewayDAO {

    public static String executeSql(String sqlStatement) {
        if (sqlStatement == null || sqlStatement.trim().length() < 6) {
            return "<p>Please enter a valid SQL statement.</p>";
        }

        String trimmedSql = sqlStatement.trim();
        String sqlType = trimmedSql.substring(0, 6);

        try (Connection connection = DBUtil.getConnection();
             Statement statement = connection.createStatement()) {

            if (sqlType.equalsIgnoreCase("select")) {
                try (ResultSet resultSet = statement.executeQuery(trimmedSql)) {
                    return SQLUtil.getHtmlTable(resultSet);
                }
            } else {
                int rowsAffected = statement.executeUpdate(trimmedSql);
                if (rowsAffected == 0) {
                    return "<p>The statement executed successfully.</p>";
                } else {
                    return "<p>The statement executed successfully.<br>"
                            + rowsAffected + " row(s) affected.</p>";
                }
            }

        } catch (ClassNotFoundException e) {
            return "<p>Error loading the database driver:<br>" + e.getMessage() + "</p>";
        } catch (SQLException e) {
            return "<p>Error executing the SQL statement:<br>" + e.getMessage() + "</p>";
        }
    }
}