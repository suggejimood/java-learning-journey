package httpjdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NoteRepository {

    private static final String INSERT = "INSERT INTO notes (title) VALUES (?)";

    public static void createTable(Connection c) throws SQLException {
        try (Statement statement = c.createStatement()) {
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS notes (
                        id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        title TEXT NOT NULL,
                        created_at TIMESTAMPTZ NOT NULL DEFAULT now()
                    )
                    """);
        }
    }

    public static long insert(Connection c, String title) throws SQLException {
        try (PreparedStatement statement = c.prepareStatement(INSERT + " RETURNING id")) {
            statement.setString(1, title);
            
            try (ResultSet result = statement.executeQuery()) {
                result.next();
                return result.getLong("id");
            }
        }
    }

    public static Optional<Note> findById(Connection c, long id) throws SQLException {
        try (PreparedStatement statement = c.prepareStatement("SELECT id, title FROM notes WHERE id = ?")) {
            statement.setLong(1, id);

            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(toNote(result)) : Optional.empty();
            }
        }
    }

    public static List<Note> findAll(Connection c) throws SQLException {
        try (PreparedStatement statement = c.prepareStatement("SELECT id, title FROM notes ORDER BY id");
                ResultSet result = statement.executeQuery()) {
            List<Note> notes = new ArrayList<>();

            while (result.next()) {
                notes.add(toNote(result));
            }

            return notes;
        }
    }

    public static void insertAll(Connection c, List<String> titles) throws SQLException {
        boolean autoCommit = c.getAutoCommit();
        c.setAutoCommit(false);

        try (PreparedStatement statement = c.prepareStatement(INSERT)) {
            for (String title : titles) {
                statement.setString(1, title);
                statement.addBatch();
            }
            statement.executeBatch();
            c.commit();
        } catch (SQLException e) {
            c.rollback();
            throw e;
        } finally {
            c.setAutoCommit(autoCommit);
        }
    }

    private static Note toNote(ResultSet result) throws SQLException {
        return new Note(result.getLong("id"), result.getString("title"));
    }
}
