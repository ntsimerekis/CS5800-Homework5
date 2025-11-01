package proxy;

import java.util.ArrayList;
import java.util.List;

public class SongProxy implements SongService {

    private final SongServer songServer;

    private final List<Song> songs = new ArrayList<Song>();

    public SongProxy(final SongServer songServer) {
        this.songServer = songServer;
    }

    @Override
    public Song searchById(Integer songID) {

        if (songID == null) {
            return new Song("", "", "", 0);
        }

        final Song[] retrunedSong = new Song[1];

        songs.stream()
                .filter(song -> {return song.getSongId().equals(songID);})
                .findAny()
                .ifPresentOrElse(song -> {
                    retrunedSong[0] = song;
                },
                () -> {
                    final Song songFromServer = songServer.searchById(songID);
                    songs.add(songFromServer);
                    retrunedSong[0] = songFromServer;
                });

        return retrunedSong[0];
    }

    @Override
    public List<Song> searchByTitle(String title) {
        final List<Song> cachedSongs =
                songs.stream()
                        .filter(song -> song.getTitle().equals(title))
                        .toList();

        if (cachedSongs.isEmpty()) {
            final List<Song> serverSongs = songServer.searchByTitle(title);
            songs.addAll(serverSongs);

            return serverSongs;        }

        return cachedSongs;
    }

    @Override
    public List<Song> searchByAlbum(String album) {
        final List<Song> cachedSongs =
                songs.stream()
                        .filter(song -> song.getAlbum().equals(album))
                        .toList();

        if (cachedSongs.isEmpty()) {
            final List<Song> serverSongs = songServer.searchByAlbum(album);
            songs.addAll(serverSongs);

            return serverSongs;
        }

        return cachedSongs;
    }
}
