package proxy;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SongServer implements SongService {

    private final List<Song> songs = new ArrayList<Song>();

    public void addSong(final Song song) {
        songs.add(song);
    }

    @Override
    public Song searchById(Integer songID) {
        wait1Second();
        if (songID == null) {
            return new Song("", "", "", 0);
        }

        return songs.stream().filter(song -> { return song.getSongId().equals(songID);}).findAny().orElse(null);
    }

    @Override
    public List<Song> searchByTitle(String title) {
        wait1Second();
        if (title == null) {
            return List.of();
        }

        return
            songs.stream()
                    .filter(song -> song.getTitle().equals(title))
                    .toList();
    }

    @Override
    public List<Song> searchByAlbum(String album) {
        wait1Second();
        if (album == null) {
            return List.of();
        }

        return
            songs.stream()
                    .filter(song -> song.getAlbum().equals(album))
                    .toList();
    }

    private void wait1Second() {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
