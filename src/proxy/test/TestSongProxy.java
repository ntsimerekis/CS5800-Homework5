package proxy.test;

import proxy.Song;
import proxy.SongProxy;
import proxy.SongServer;

import java.util.List;

public class TestSongProxy {

    private final SongProxy songProxy;

    public void runAll() {
        System.out.println("SongProxy searchID test");
        System.out.println(testSearchID());
        System.out.println("SongProxy searchTitle test");
        System.out.println(testSearchTitle());
        System.out.println("SongProxy searchAlbum test");
        System.out.println(testSearchAlbum());
    }

    public TestSongProxy() {
        final SongServer songServer = new SongServer();

        this.songProxy = new SongProxy(songServer);
    }

    public boolean testSearchID() {
        Song songs = songProxy.searchById(null);

        return songs != null;
    }

    public boolean testSearchTitle() {
        List<Song> songs = songProxy.searchByTitle(null);

        if (songs != null) {
            return songs.isEmpty();
        }

        return false;
    }

    public boolean testSearchAlbum() {
        List<Song> songs = songProxy.searchByAlbum(null);
        if (songs != null) {
            return songs.isEmpty();
        }

        return false;
    }
}
