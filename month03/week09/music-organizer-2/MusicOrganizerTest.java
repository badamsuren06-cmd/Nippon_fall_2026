import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;

/**
 * MusicOrganizer-ийн тест. Бүгд ногоон болтол MusicOrganizer-ийг засна.
 */
public class MusicOrganizerTest {
    private MusicOrganizer organizer;

    @BeforeEach
    public void setUp() {
        organizer = new MusicOrganizer();
    }

    @Test
    public void newOrganizerIsEmpty() {
        assertEquals(0, organizer.getNumberOfSongs());
    }

    @Test
    public void addSongIncreasesCount() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        assertEquals(2, organizer.getNumberOfSongs());
    }

    @Test
    public void getSongKeepsTheOrder() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        assertEquals("Хаврын салхи", organizer.getSong(0).getTitle());
        assertEquals("Шөнийн гэрэл", organizer.getSong(1).getTitle());
    }

    @Test
    public void badIndexGivesNull() {
        assertNull(organizer.getSong(0));
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        assertNull(organizer.getSong(1));
        assertNull(organizer.getSong(-1));
    }

    @Test
    public void emptyTotalIsZero() {
        assertEquals(0, organizer.getTotalSeconds());
    }

    @Test
    public void totalAddsAllSongs() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        organizer.addSong(new Song("Тал нутаг", "Номин", 203));
        assertEquals(630, organizer.getTotalSeconds());
    }

    @Test
    public void countByArtistUsesEquals() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        organizer.addSong(new Song("Тал нутаг", "Номин", 203));
        // Гараас оруулсан текст шиг шинэ String объект
        assertEquals(2, organizer.countByArtist(new String("Номин")));
        assertEquals(1, organizer.countByArtist("Тэмүүлэн"));
    }

    @Test
    public void unknownArtistHasNoSongs() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        assertEquals(0, organizer.countByArtist("Болд"));
    }

    @Test
    public void findSongReturnsFirstMatch() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        organizer.addSong(new Song("Хаврын салхи", "Болд", 210));

        Song found = organizer.findSong(new String("Хаврын салхи"));
        assertNotNull(found);
        assertEquals("Хаврын салхи", found.getTitle());
        assertEquals("Номин", found.getArtist());
    }

    @Test
    public void findSongReturnsNullWhenMissingOrNull() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        assertNull(organizer.findSong("Байхгүй дуу"));
        assertNull(organizer.findSong(null));
    }

    @Test
    public void getSongsByArtistPreservesOrder() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        organizer.addSong(new Song("Тал нутаг", "Номин", 203));

        ArrayList<Song> nominsSongs = organizer.getSongsByArtist(new String("Номин"));
        assertEquals(2, nominsSongs.size());
        assertEquals("Хаврын салхи", nominsSongs.get(0).getTitle());
        assertEquals("Тал нутаг", nominsSongs.get(1).getTitle());
        assertTrue(organizer.getSongsByArtist("Болд").isEmpty());
        assertTrue(organizer.getSongsByArtist(null).isEmpty());
    }

    @Test
    public void getLongestSongHandlesEmptyAndTies() {
        assertNull(organizer.getLongestSong());

        organizer.addSong(new Song("Урт дуу 1", "Номин", 250));
        organizer.addSong(new Song("Богино дуу", "Тэмүүлэн", 180));
        organizer.addSong(new Song("Урт дуу 2", "Болд", 250));

        Song longest = organizer.getLongestSong();
        assertNotNull(longest);
        assertEquals("Урт дуу 1", longest.getTitle());
        assertEquals(250, longest.getSeconds());
    }

    @Test
    public void sortByLengthOrdersShortestFirst() {
        organizer.addSong(new Song("Дунд дуу", "Номин", 210));
        organizer.addSong(new Song("Урт дуу", "Тэмүүлэн", 300));
        organizer.addSong(new Song("Богино дуу", "Болд", 120));

        organizer.sortByLength();

        assertEquals("Богино дуу", organizer.getSong(0).getTitle());
        assertEquals("Дунд дуу", organizer.getSong(1).getTitle());
        assertEquals("Урт дуу", organizer.getSong(2).getTitle());
    }
}