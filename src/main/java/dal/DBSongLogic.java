package dal;

import java.sql.SQLException;

public class DBSongLogic {

    public void addSong() throws SQLException {

        public void addSong(Song song) {

            String sql = "INSERT INTO Songs " +
                    "(title, artist, genre, duration, filePath) " +
                    "VALUES (?, ?, ?, ?, ?)";

            try (Connection connection =
                         DatabaseConnection.getConnection();

                 PreparedStatement statement =
                         connection.prepareStatement(
                                 sql,
                                 Statement.RETURN_GENERATED_KEYS
                         )) {

                statement.setString(1, song.getTitle());
                statement.setString(2, song.getArtist());
                statement.setString(3, song.getCategory());
                statement.setInt(4, song.getDuration());
                statement.setString(5, song.getFilePath());

                statement.executeUpdate();

                ResultSet keys = statement.getGeneratedKeys();

                if (keys.next()) {
                    song.setId(keys.getInt(1));
                }

            } catch (SQLException e) {
                throw new RuntimeException("Could not add song", e);
            }
        }


    }

    public void removeSong() throws SQLException {

    }

    public void getAllSongs() throws SQLException {

    }
}
