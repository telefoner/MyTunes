package bll;

import be.Song;

<<<<<<< Updated upstream
public class SongLogic {
    //public Song saveSong() {

    //}

    //public Song getSong() {

    //}
=======
package dk.easv.mytunes.bll;

import dk.easv.mytunes.be.Song;
import dk.easv.mytunes.dal.SongDAO;

import java.util.List;

    public class SongLogic {

        private SongDAO songDAO;

        public SongManager() {
            songDAO = new SongDAO();
        }

        public List<Song> getAllSongs() {

            return songDAO.getAllSongs();
        }
    }

>>>>>>> Stashed changes
}
