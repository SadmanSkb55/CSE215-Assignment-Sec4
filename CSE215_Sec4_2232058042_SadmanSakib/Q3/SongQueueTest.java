package Q3;

public class SongQueueTest {
    public static void main(String[] args) {
        SongQueue queue = new SongQueue(3);

        queue.addSong("Song A");
        queue.addSong("Song B");
        queue.addSong("Song C");
        queue.addSong("Song D"); 

        queue.play(); 
        queue.play(); 

        queue.addSong("Song E"); 

        queue.play(); 
        queue.play(); 
        queue.removeSong(); 
    }
}
