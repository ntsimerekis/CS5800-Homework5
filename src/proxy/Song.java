package proxy;

public class Song {

    private static Integer lastSongId = 0;

    private final Integer songId;

    private final String title;

    private final String artist;

    private final String album;

    private final Integer duration;

    public Song(String title, String artist, String album, Integer duration) {
        this.songId = lastSongId++;

        this.title = title;
        this.artist = artist;
        this.album = album;
        this.duration = duration;
    }

    public Integer getSongId() {
        return songId;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbum() {
        return album;
    }

    public Integer getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "ID: " + songId + "\t" + "Title: " + title + "\t" + "Artist: " + artist + "\t" + "Album: "+ album + "\t" + "Duration: " + duration + " minutes";
    }
}
