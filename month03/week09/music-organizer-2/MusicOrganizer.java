import java.util.ArrayList;

/**
 * MusicOrganizer — дуунуудын жагсаалт.
 * Дуунуудыг ArrayList-д хадгална; дугаар (index) 0-ээс эхэлнэ.
 */
public class MusicOrganizer {
    private ArrayList<Song> songs;

    /** Хоосон жагсаалт. */
    public MusicOrganizer() {
        songs = new ArrayList<>();
    }

    /** Жагсаалтын төгсгөлд дуу нэмнэ. */
    public void addSong(Song song) {
        songs.add(song);
    }

    /** Дууны тоо. */
    public int getNumberOfSongs() {
        return songs.size();
    }

    /** index дугаартай дуу; index буруу бол null. */
    public Song getSong(int index) {
        if (index >= 0 && index < songs.size()) {
            return songs.get(index);
        }
        return null;
    }

    /** Бүх дууг дугаартай нь хэвлэнэ. */
    public void listAllSongs() {
        int number = 1;
        for (Song song : songs) {
            System.out.println(number + ". " + song.getDetails());
            number = number + 1;
        }
    }

    /** Бүх дууны нийт секунд. */
    public int getTotalSeconds() {
        int total = 0;
        for (Song song : songs) {
            total = total + song.getSeconds();
        }
        return total;
    }

    /** artist-ийн дууны тоо. */
    public int countByArtist(String artist) {
        int count = 0;
        for (Song song : songs) {
            if (song.getArtist().equals(artist)) {
                count = count + 1;
            }
        }
        return count;
    }

    /**
     * title нэртэй эхний дуу; олдохгүй бол null.
     * TODO: давталтаар хай; текстийг equals-ээр харьцуул.
     */
    public Song findSong(String title) {
        if (title == null){
            return null;
        }
        for (Song song : songs){
            if (song != null && title.equals(song.getTitle())){
                return song;
            }
        }
        return null ;
    }

    /**
     * artist-ийн бүх дуу, жагсаалтын дарааллаар (шинэ жагсаалт).
     * TODO: шинэ ArrayList үүсгэж, тохирох дуу бүрийг нэм.
     */
    public ArrayList<Song> getSongsByArtist(String artist) {
        ArrayList<Song> matchingSongs = new ArrayList<>();
        if (artist == null) {
            return matchingSongs;
        }
        for (Song song : songs) {
            if (song != null && artist.equals(song.getArtist())) {
                matchingSongs.add(song);
            }
        }
        return matchingSongs;
    }


    /**
     * Хамгийн урт дуу; ижил урттай хэд байвал эхнийх; хоосон бол null.
     * TODO: эхний дуунаас эхлээд илүү урт дуу олдох бүрт соль.
     */
    public Song getLongestSong() {
        Song longest = null;
        
        for(Song song : songs){
        if (song == null){
                continue;
            }
        if (longest == null || song.getSeconds() > longest.getSeconds()){
            longest = song;
        }
        }
        return longest;
    }

    /**
     * Дуунуудыг богиноос урт руу эрэмбэлнэ (selection sort).
     * TODO: байрлал бүрт үлдсэн хэсгийн хамгийн богино дууг тавь.
     */
    public void sortByLength() {
        for (int i = 0; i < songs.size() - 1; i++){
            int minIndex = i;
            for (int j = i + 1; j < songs.size(); j++){
                Song current = songs.get(j);
                Song shortest = songs.get(minIndex);
                
            if (current != null && (shortest == null || current.getSeconds() < shortest.getSeconds())){
                minIndex = j;
            }
            }
            if (minIndex != i){
                Song temp = songs.get(i);
                songs.set(i, songs.get(minIndex));
                songs.set(minIndex, temp);
            }
        }
    }
}
