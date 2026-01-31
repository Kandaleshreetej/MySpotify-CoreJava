class Song {
    private String title;
    private String artist;
    private String album;
    private String genre;
    private int duration; // seconds

    public Song(String title, String artist, String album, String genre, int duration) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.genre = genre;
        this.duration = duration;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getGenre() { return genre; }
    public int getDuration() { return duration; }

    public String getDurationMMSS() {
        return String.format("%02d:%02d", duration / 60, duration % 60);
    }

    @Override
    public String toString() {
        return title + " | " + artist + " | " + album + " | " + genre +
               " | " + getDurationMMSS();
    }
}

