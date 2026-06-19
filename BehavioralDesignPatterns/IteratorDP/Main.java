package BehavioralDesignPatterns.IteratorDP;

public class Main {
    public static void main(String[] args) {
        ConcretePlaylist playlist = new ConcretePlaylist();
    
        playlist.addSong("Fate of ophelia", "Taylor Swift");
        playlist.addSong("Tum se hi", "Mohit Chauhan");
        
        Iterator<Song> iter = playlist.createIterator();
        while(iter.hasNext()) {
            Song song = iter.next();
            song.getSong();
        }
    }
}
