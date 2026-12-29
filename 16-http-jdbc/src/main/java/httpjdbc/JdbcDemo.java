package httpjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class JdbcDemo {

    private static final String URL = "jdbc:postgresql://localhost:5433/notes";

    public static void main(String[] args) throws SQLException {
        try (Connection connection = DriverManager.getConnection(URL, "notes", "notes")) {
            NoteRepository.createTable(connection);

            long id = NoteRepository.insert(connection, "Java öğren");
            System.out.println("findById: " + NoteRepository.findById(connection, id).map(Note::title));
            System.out.println("findById(-1): " + NoteRepository.findById(connection, -1));

            NoteRepository.insertAll(connection, List.of("Spring", "Kafka"));
            int before = NoteRepository.findAll(connection).size();

            try {
                NoteRepository.insertAll(connection, Arrays.asList("Geçerli", null));
            } catch (SQLException e) {
                System.out.println("rollback, SQLState: " + e.getSQLState());
            }
            
            int after = NoteRepository.findAll(connection).size();
            System.out.println("kayıt sayısı değişmedi: " + (before == after));
        }
    }
}
