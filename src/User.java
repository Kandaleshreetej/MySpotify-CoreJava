import java.util.*;

class User {
    private String username;
    private String password;
    private HashMap<String, ArrayList<Song>> playlists;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        playlists = new HashMap<>();
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public HashMap<String, ArrayList<Song>> getPlaylists() {
        return playlists;
    }

    public void createPlaylist(String name) throws PlaylistException {
        if (playlists.containsKey(name))
            throw new PlaylistException("Playlist already exists");
        playlists.put(name, new ArrayList<>());
    }

    public void deletePlaylist(String name) throws PlaylistException {
        if (!playlists.containsKey(name))
            throw new PlaylistException("Playlist not found");
        playlists.remove(name);
    }
}

