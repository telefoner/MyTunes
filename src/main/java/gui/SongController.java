package gui;

import be.MyTunesException;
import be.Song;
import bll.SongLogic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class SongController {

    @FXML
    private Label lblSong;

    @FXML
    private TextField titleField;

    @FXML
    private TextField artistField;

    @FXML
    private TextField timeField;

    @FXML
    private TextField fileField;

    @FXML
    private ComboBox<String> genreField;

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnSave;

    private Song song;

    private Controller.WindowMode mode;

    private int durationSeconds;

    SongLogic songLogic = new SongLogic();

    public void setMode(Controller.WindowMode mode, Stage stage, Song song){
        this.mode = mode;
        this.song = song;
        if (mode == Controller.WindowMode.create) {
            stage.setTitle("Add new song");
            titleField.clear();
            artistField.clear();
            genreField.setValue(null);
            timeField.clear();
            fileField.clear();
        } else {
            stage.setTitle("Edit existing song");
            lblSong.setText("Edit existing song");
            titleField.setText(song.getTitle());
            artistField.setText(song.getArtist());
            genreField.setValue(song.getCategory());
            durationSeconds = song.getDurationSeconds();
            timeField.setText(song.formatTime(durationSeconds));
            fileField.setText(song.getFilePath());
        }

    }

    public void initialize(){
        genreField.getItems().addAll("EDM", "Rock", "Metal", "Punk", "Pop", "Rap", "RNB", "Classic", "Lo-Fi", "Noise", "Jazz", "Blues", "Country", "Other");
        timeField.setEditable(false);
    }
    @FXML
    private void saveBtnClicked(ActionEvent actionEvent) {
        try {
            String title = titleField.getText();
            String artist = artistField.getText();
            String category = genreField.getValue();
            if (category == null) {
                category = "";
            }
            String filePath = fileField.getText();

            File file = new File(filePath);

            if (!file.exists()) {
                Controller.showError("Music file not found!");
                return;
            }

            durationSeconds = songLogic.getAudioDuration(file);
            timeField.setText(Song.formatTime(durationSeconds));
            int duration = durationSeconds;

            if (mode == Controller.WindowMode.create) {

                Song newSong = new Song(
                        title,
                        artist,
                        category,
                        duration,
                        filePath
                );

                songLogic.createSong(newSong);

            } else {

                song.setTitle(title);
                song.setArtist(artist);
                song.setCategory(category);
                song.setDurationSeconds(duration);
                song.setFilePath(filePath);

                songLogic.updateSong(song);
            }
            ((Stage) btnSave.getScene().getWindow()).close();
        } catch (be.MyTunesException e){
            Controller.showError(e.getMessage());
        }
    }

    @FXML
    private void undoBtnClicked(ActionEvent actionEvent) {
        ((Stage)btnCancel.getScene().getWindow()).close();
    }

    @FXML
    private void onChooseBtnClicked(ActionEvent actionEvent) {
        FileChooser filechooser = new FileChooser();
        filechooser.setTitle("Find your song");

        filechooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Audio Files", "*.mp3", "*.wav"));
        File file = filechooser.showOpenDialog(fileField.getScene().getWindow());

        if (file != null) {
            fileField.setText(file.getAbsolutePath());
        }
        try {
            durationSeconds = songLogic.getAudioDuration(file);
            timeField.setText(Song.formatTime(durationSeconds));
        }
        catch(MyTunesException e){
            Controller.showError(e.getMessage());
        }
    }
}
