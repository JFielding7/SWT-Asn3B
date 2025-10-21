import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the Functionality of Playlist Class
 * @author Joe Fielding
 * @since 10-20-2025
 */
class TestPlaylist {
    Playlist playlist;

    /**
     * Initialize an empty playlist before each test
     */
    @BeforeEach
    void setUp() {
        playlist = new Playlist("playlist");
    }

    /**
     * Destroy the playlist
     */
    @AfterEach
    void tearDown() {
        playlist = null;
    }

    /**
     * Tests adding a song to the playlist
     */
    @Test
    void testAdd() {
        playlist.addSong(new Song("song", "artist", 1));

        playlist.viewSongs();

        assertEquals(1, playlist.songs.size());
    }

    /**
     * Test removing a song from the playlist
     */
    @Test
    void testAddThenRemove() {
        playlist.addSong(new Song("song", "artist", 1));

        playlist.removeSong(new String("song"));
        playlist.viewSongs();

        assertEquals(0, playlist.songs.size());
    }

    /**
     * Test remove multiple songs that share the same name
     */
    @Test
    void testDoubleRemove() {
        playlist.addSong(new Song("a", "artist", 1));
        playlist.addSong(new Song("a", "artist", 1));

        // I am assuming that this is supposed to remove every song with this name, not clear from README
        playlist.removeSong(new String("a"));
        playlist.viewSongs();

        assertEquals(0, playlist.songs.size());
    }
}
