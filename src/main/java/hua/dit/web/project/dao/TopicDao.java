package hua.dit.web.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hua.dit.web.project.util.Database;
import hua.dit.web.project.model.Topic;

public class TopicDao {

    private static final String FIND_ALL_SQL = """
            SELECT *
            FROM topics
            ORDER BY id
            """;

    private static final String INSERT_SQL = """
        INSERT INTO topics
        VALUES (NULL, ?, ?)
        """;

    public List<Topic> findAll() throws SQLException {
        List<Topic> topics = new ArrayList<>();

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL_SQL);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                topics.add(new Topic(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("description")
                ));
            }
        }

        return topics;
    }

    public boolean create(String name, String description) throws SQLException {
        try (Connection connection = Database.getConnection();
            PreparedStatement statement = connection.prepareStatement(INSERT_SQL)) {

            statement.setString(1, name);
            statement.setString(2, description);

            return statement.executeUpdate() == 1;
        }
    }
}