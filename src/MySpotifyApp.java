
import java.util.*;

public class MySpotifyApp {

    static Scanner sc = new Scanner(System.in);
    static HashMap<String, User> users = new HashMap<>();
    static ArrayList<Song> library = new ArrayList<>();
    static User currentUser = null;

    public static void main(String[] args) {

        loadSongs();

        while (true) {
            try {
                if (currentUser == null)
                    authMenu();
                else
                    userMenu();
            } catch (Exception e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }

    // ================= AUTH =================
    static void authMenu() throws AuthenticationException {
        System.out.println("\n🎧 MySpotify");
        System.out.println("1. Sign Up");
        System.out.println("2. Sign In");
        System.out.println("3. Exit");
        System.out.print("Choice: ");
        int ch = sc.nextInt();

        sc.nextLine();

        switch (ch) {
            case 1 -> signUp();
            case 2 -> signIn();
            case 3 -> System.exit(0);
            default -> System.out.println("Invalid choice");
        }
    }

    static void signUp() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();
        users.put(u, new User(u, p));
        System.out.println("✅ Registration successful");
    }

    static void signIn() throws AuthenticationException {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        if (!users.containsKey(u) || !users.get(u).getPassword().equals(p))
            throw new AuthenticationException("Invalid credentials");

        currentUser = users.get(u);
        System.out.println("✅ Welcome " + u);
    }

    // ================= USER MENU =================
    static void userMenu() throws PlaylistException, InterruptedException {
        System.out.println("\n🎵 User Menu");
        System.out.println("1. View Songs");
        System.out.println("2. Search Songs");
        System.out.println("3. Create Playlist");
        System.out.println("4. Add Song to Playlist");
        System.out.println("5. View Playlists");
        System.out.println("6. Play Song");
        System.out.println("7. Logout");
        System.out.print("Choice: ");
        int ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1 -> showLibrary();
            case 2 -> searchSongs();
            case 3 -> createPlaylist();
            case 4 -> addSongToPlaylist();
            case 5 -> viewPlaylists();
            case 6 -> playSong();
            case 7 -> currentUser = null;
        }
    }

    // ================= FEATURES =================
    static void loadSongs() {
        library.add(new Song("Kesariya", "Arijit Singh", "Brahmastra", "Romantic", 240));
        library.add(new Song("Believer", "Imagine Dragons", "Evolve", "Rock", 210));
        library.add(new Song("Shape of You", "Ed Sheeran", "Divide", "Pop", 230));
        library.add(new Song("Arz Kiya Hai", "Anuv Jain", "Own", "Pop", 240));
        
    }

    static void showLibrary() {
        library.forEach(System.out::println);
    }

    static void searchSongs() {
        System.out.print("Search by title/artist/genre: ");
        String key = sc.nextLine().toLowerCase();

        library.stream()
               .filter(s -> s.getTitle().toLowerCase().contains(key)
                         || s.getArtist().toLowerCase().contains(key)
                         || s.getGenre().toLowerCase().contains(key))
               .forEach(System.out::println);
    }

    static void createPlaylist() throws PlaylistException {
        System.out.print("Playlist name: ");
        String name = sc.nextLine();
        currentUser.createPlaylist(name);
        System.out.println("✅ Playlist created");
    }

    static void addSongToPlaylist() throws PlaylistException {
        System.out.print("Playlist name: ");
        String pname = sc.nextLine();

        ArrayList<Song> plist = currentUser.getPlaylists().get(pname);
        if (plist == null)
            throw new PlaylistException("Playlist not found");

        showLibrary();
        System.out.print("Song number: ");
        int i = sc.nextInt() - 1;

        if (plist.contains(library.get(i)))
            throw new PlaylistException("Duplicate song");

        plist.add(library.get(i));
        System.out.println("Song added");
    }

    static void viewPlaylists() throws PlaylistException {
        if (currentUser.getPlaylists().isEmpty())
            throw new PlaylistException("No playlists");

        currentUser.getPlaylists().forEach((k, v) -> {
            int total = v.stream().mapToInt(Song::getDuration).sum();
            System.out.println("\n🎶 " + k + " | Total Time: " +
                String.format("%02d:%02d", total / 60, total % 60));
            v.forEach(System.out::println);
        });
    }

    static void playSong() throws InterruptedException {
        showLibrary();
        System.out.print("Song number: ");
        int i = sc.nextInt() - 1;
        Song s = library.get(i);

        System.out.println("▶ Now Playing: " + s);
        Thread.sleep(2000); // simulation
    }
}
