package hua.dit.web.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import hua.dit.web.project.util.Database;

public class MessageDao {

    private static final String INSERT_MESSAGE_SQL = """
            INSERT INTO messages
            VALUES (NULL, ?, ?, ?, NULL)
            """;

    private static final String COUNT_MESSAGES_SQL = """
            SELECT count(*)
            FROM messages
            WHERE topic_id = ?
            """;

    public int createAndCount(int topicId, int userId, String message) throws SQLException {
        try (Connection connection = Database.getConnection();
             PreparedStatement insertStatement = connection.prepareStatement(INSERT_MESSAGE_SQL);
             PreparedStatement countStatement = connection.prepareStatement(COUNT_MESSAGES_SQL)) {

            insertStatement.setInt(1, topicId);
            insertStatement.setInt(2, userId);
            insertStatement.setString(3, message);
            insertStatement.executeUpdate();

            countStatement.setInt(1, topicId);

            try (ResultSet resultSet = countStatement.executeQuery()) {
                resultSet.next();
                return resultSet.getInt(1);
            }
        }
    }
}