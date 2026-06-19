package BehavioralDesignPatterns.IteratorDP;

public class Song {
    private String name;
    private String singer;

    Song(String name, String singer) {
        this.name = name;
        this.singer = singer;
    }

    public void getSong() {
        System.out.println(name + " by " + singer);
    }
}
