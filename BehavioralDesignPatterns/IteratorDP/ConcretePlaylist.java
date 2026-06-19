package BehavioralDesignPatterns.IteratorDP;

import java.util.ArrayList;
import java.util.List;

public class ConcretePlaylist implements Playlist{
    private List<Song> songs = new ArrayList<>();

    public void addSong(String name, String singer) {
        songs.add(new Song(name, singer));
    }

    public List<Song> getSongs() {
        return songs;
    }

    @Override
    public Iterator<Song> createIterator() {
        return new PlaylistIterator(this);
    }
}
