package gui;

import be.MyTunesException;
import bll.DBConnectionSettler;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch( args);}


    @Override
    public void start(Stage stage) throws Exception {
        try {
            DBConnectionSettler.setConnection();
        } catch (MyTunesException e) {
            MainController.showError(e.getMessage());
        }
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 600);
        stage.setTitle("MyTunes");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
