
public class Song {

    private String artist;
    private String name;
    private int duration;

    public Song(String artist, String name, int duration) {
        this.artist = artist;
        this.name = name;
        this.duration = duration;
    }

    @Override
    public boolean equals(Object compared) {

        if (this == compared) {
            return true;
        }

        if (!(compared instanceof Song)) {
            return false;
        }

        Song comparedSong = (Song) compared;

        return this.artist.equals(comparedSong.artist)
                && this.name.equals(comparedSong.name)
                && this.duration == comparedSong.duration;
    }
}
