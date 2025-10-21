import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.time.Duration;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

/**
 * Tests the Functionality of Manager Class, this is the class the handles the user interactions
 * @author Joe Fielding
 * @since 10-20-2025
 */
class TestManager {
    /**
     * This test case shows the null pointer exception when the user enters a name of a playlist that does not exist
     */
    @Test
    void testViewInvalidPlaylist() {
        String userInput = "b\n";
        System.setIn(new ByteArrayInputStream(userInput.getBytes()));

        Library library = new Library();
        library.addPlaylist(new Playlist("a"));

        Manager.handleViewPlaylistChoice(new Scanner(System.in), library);
    }

    /**
     * This test case shows the bug with the extra space at the end of the song name
     */
    @Test
    void testHandleRemoveSongChoice() {
        String title = "song\n";
        System.setIn(new ByteArrayInputStream(title.getBytes()));

        Playlist playlist = new Playlist("");
        playlist.addSong(new Song("song", "", 0));

        Manager.handleRemoveSongChoice(new Scanner(System.in), playlist);

        assertEquals(0, playlist.songs.size());
    }

    /**
     * Shows the bug of not stripping off the new line from stdin when invalid duration is given
     */
    @Test
    void testInvalidSongDuration() {
        String userInput = "title\nartist\ne";
        System.setIn(new ByteArrayInputStream(userInput.getBytes()));

        Playlist playlist = new Playlist("");

        assertTimeoutPreemptively(
            Duration.ofSeconds(1),
            () -> Manager.handleAddSongChoice(new Scanner(System.in), playlist)
        );
    }
}
