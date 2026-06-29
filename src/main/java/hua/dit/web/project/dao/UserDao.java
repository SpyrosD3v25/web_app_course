package hua.dit.web.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.OptionalInt;

import hua.dit.web.project.util.Util;
import hua.dit.web.project.util.Database;

public class UserDao {

    private static final String UPDATE_PASSWORD_SQL = """
            UPDATE users
            SET upasshash = ?
            WHERE id IN (
                SELECT id FROM users WHERE uname = ? AND upasshash = ?
            )
            """;

    private static final String AUTHENTICATE_SQL = """
            SELECT id
            FROM users
            WHERE uname = ? AND upasshash = ?
            """;

    public boolean updatePassword(String username, String currentPassword, String newPassword)
            throws SQLException {

        String currentPasswordHash = Util.getHash256(currentPassword);
        String newPasswordHash = Util.getHash256(newPassword);

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_PASSWORD_SQL)) {

            statement.setString(1, newPasswordHash);
            statement.setString(2, username);
            statement.setString(3, currentPasswordHash);

            return statement.executeUpdate() == 1;
        }
    }

    public OptionalInt authenticate(String username, String password) throws SQLException {
        String passwordHash = Util.getHash256(password);

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(AUTHENTICATE_SQL)) {

            statement.setString(1, username);
            statement.setString(2, passwordHash);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return OptionalInt.of(resultSet.getInt("id"));
                }

                return OptionalInt.empty();
            }
        }
    }
}