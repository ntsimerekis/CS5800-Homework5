package proxy;

public class SongDriver {
    public static void main(String[] args) {
        final SongServer songServer = new SongServer();

        songServer.addSong(new Song("The Mollusk", "Ween", "The Mollusk", 2));
        songServer.addSong(new Song("Ocean Man", "Ween", "The Mollusk", 2));

        songServer.addSong(new Song("Amoeba", "Adolescents", "Blue Album", 3));
        songServer.addSong(new Song("Pop Life", "Prince", "Around The World In A Day", 4));
        songServer.addSong(new Song("You Get What You Give", "The New Radicals", "Maybe You've Been Brainwashed Too", 4));
        songServer.addSong(new Song("Big Poppa", "The Notoroious B.I.G", "Ready To Die", 5));

        final SongProxy songProxy = new SongProxy(songServer);

        System.out.println("Searching proxy for Songs by Album The Mollusk");
        System.out.println("Look 4 second wait!");
        System.out.println(songProxy.searchByAlbum("The Mollusk"));
        System.out.println("No more wait!");
        System.out.println(songProxy.searchByAlbum("The Mollusk"));

        System.out.println("Searching proxy for Amoeba");
        System.out.println("Look 4 second wait!");
        System.out.println(songProxy.searchByTitle("Amoeba"));
        System.out.println("No more wait!");
        System.out.println(songProxy.searchByTitle("Amoeba"));


    }
}
