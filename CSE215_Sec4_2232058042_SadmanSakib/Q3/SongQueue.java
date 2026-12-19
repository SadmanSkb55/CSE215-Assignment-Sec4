package Q3;

public class SongQueue {
    private String[] songQueue;
    private int front;
    private int rear;
    private int maxSize;

    public SongQueue() {
        maxSize = 5;
        front = 0;
        rear = -1;
        songQueue = new String[maxSize];
    }

    public SongQueue(int size) {
        maxSize = size;
        front = 0;
        rear = -1;
        songQueue = new String[maxSize];
    }

    public boolean isFull() {
        return rear == maxSize - 1;
    }

    public boolean isEmpty() {
        return front > rear;
    }

    public void addSong(String song) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot add song.");
            return;
        }
        rear++;
        songQueue[rear] = song;
    }

    public void removeSong() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No song to remove.");
            return;
        }
        front++;
    }

    public void play() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No song to play.");
            return;
        }
        System.out.println("Playing: " + songQueue[front]);
        removeSong();
    }
}
