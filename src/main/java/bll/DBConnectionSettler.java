package bll;

import be.MyTunesException;
import dal.DBConnector;


public class DBConnectionSettler {
    public static void setConnection() throws MyTunesException {
        DBConnector.connectDb();
    }
}
