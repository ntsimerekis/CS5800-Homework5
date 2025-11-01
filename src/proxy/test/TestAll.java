package proxy.test;

public class TestAll {
    public static void main(String[] args) {
        TestSongProxy proxy = new TestSongProxy();
        TestSongServer server = new TestSongServer();

        proxy.runAll();
        server.runAll();
    }
}
