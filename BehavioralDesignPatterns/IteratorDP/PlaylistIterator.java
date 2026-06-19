package BehavioralDesignPatterns.IteratorDP;

public class PlaylistIterator implements Iterator<Song> {
    ConcretePlaylist playlist;
    int index = 0; // Index of the current song

    PlaylistIterator(ConcretePlaylist playlist) {
        this.playlist = playlist;
    }

    @Override
    public boolean hasNext() {
        if(index < playlist.getSongs().size()) {
            return true;
        } else return false;
    }

    @Override
    public Song next() {
        return playlist.getSongs().get(index++);
    }

}
