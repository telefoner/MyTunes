package gui;

import be.MyTunesException;
import be.Playlist;
import bll.PlaylistLogic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PlaylistController {
    private MainController.WindowMode mode;

    @FXML
    private TextField inputPlaylistName;

    @FXML
    private Label playlistLbl;

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnSave;

    private Playlist playlist;

    PlaylistLogic playlistLogic = new PlaylistLogic();

    public void setMode(MainController.WindowMode mode, Stage stage, Playlist playlist) {
        this.mode = mode;
        this.playlist = playlist;
        if (mode == MainController.WindowMode.create) {
            stage.setTitle("Add a playlist");
        } else {
            stage.setTitle("Edit existing playlist");
            inputPlaylistName.setText(playlist.getName());
            playlistLbl.setText("Edit existing playlist");
        }
    }

    @FXML
    public void btnSaveClicked(ActionEvent actionEvent) throws MyTunesException {
        String name = inputPlaylistName.getText();
        try {
            if (mode == MainController.WindowMode.create) {

                Playlist newPlaylist = new Playlist(
                        name
                );
                playlistLogic.createPlaylist(newPlaylist);

            } else {
                playlist.setName(name);
                playlistLogic.renamePlaylist(playlist);
            }
            ((Stage) btnSave.getScene().getWindow()).close();
        } catch (MyTunesException e) {
            MainController.showError(e.getMessage());
        }
    }

    @FXML
    public void btnCancelClicked(ActionEvent actionEvent) {
        ((Stage)btnCancel.getScene().getWindow()).close();
    }
}
