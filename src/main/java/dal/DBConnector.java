package dal;

import be.MyTunesException;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;


public class DBConnector {

    private static SQLServerDataSource ds = new SQLServerDataSource();

    public static void connectDb() throws MyTunesException {
        String serverName = "";
        String databaseName = "";
        String user = "";
        String password = "";

        File config = new File("src/main/resources/config.settings");

        if (!config.exists()) {
            throw new MyTunesException("Configuration file config.settings was not found. Please create and fill in the configuration file with your server credentials.");
        }

        try (Scanner reader = new Scanner(config)) {
            serverName = reader.nextLine().split("=", 2)[1];
            databaseName = reader.nextLine().split("=", 2)[1];
            user = reader.nextLine().split("=", 2)[1];
            password = reader.nextLine().split("=", 2)[1];
        } catch (Exception e) {
            throw new MyTunesException("Could not read config.settings. Please check the file.");
        }

        ds.setServerName(serverName);
        ds.setPortNumber(1433);
        ds.setDatabaseName(databaseName);
        ds.setUser(user);
        ds.setPassword(password);
        ds.setTrustServerCertificate(true);
        //if server doesn't connect for 5 seconds, stop connecting.
        ds.setLoginTimeout(5);

        try (Connection con = ds.getConnection()) {
            System.out.println("Connected to " + con.getCatalog());
        } catch (SQLException e) {
            throw new MyTunesException("Could not connect to the database. Please check your config.settings file and server connection");
        }

    }
    public static Connection getConnection() throws SQLException {
        return ds.getConnection();
    }
}
