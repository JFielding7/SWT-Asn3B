import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the Functionality of Library Class
 * @author Joe Fielding
 * @since 10-20-2025
 */
class TestLibrary {
    Library library;

    /**
     * Initialize an empty library before each test
     */
    @BeforeEach
    void setUp() {
        library = new Library();
    }

    /**
     * Destroy the library
     */
    @AfterEach
    void tearDown() {
        library = null;
    }

    /**
     * Shows the bug of skipping index 0 in the list of playlists when removing
     */
    @Test
    void testAddThenRemove() {
        library.addPlaylist(new Playlist(new String("a")));

        library.removePlaylist(new String("a"));

        assertEquals(0, library.playlists.size());
    }

    /**
     * Shows the bug of allowing 2 playlists with the same name
     */
    @Test
    void testDoubleAdd() {
        Playlist playlist = new Playlist(new String("a"));
        library.addPlaylist(playlist);

        playlist = new Playlist(new String("a"));
        library.addPlaylist(playlist);

        assertEquals(1, library.playlists.size());
    }

    /**
     * Tests the lookup methods
     */
    @Test
    void testDisplay() {
        Playlist playlistA = new Playlist(new String("a"));
        playlistA.addSong(new Song("a", "", 0));
        library.addPlaylist(playlistA);

        Playlist playlistB = new Playlist(new String("b"));
        library.addPlaylist(playlistB);

        Playlist playlist1 = library.viewPlaylist("a");
        assertEquals(playlistA, playlist1);

        playlist1 = library.viewPlaylist("b");
        assertEquals(playlistB, playlist1);

        playlist1 = library.viewPlaylist("c");
        assertNull(playlist1);

        library.displayAllPlaylists();
    }
}
