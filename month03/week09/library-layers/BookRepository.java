import java.util.ArrayList;

/**
 * BookRepository — Repository: номуудыг хадгалж, олж өгнө. Дүрэм мэдэхгүй.
 */
public class BookRepository {
    private ArrayList<Book> books;

    /** Хоосон хадгалах сан. */
    public BookRepository() {
        books = new ArrayList<>();
    }

    /** Ном нэмнэ. */
    public void add(Book book) {
        books.add(book);
    }

    /** Номын тоо. */
    public int count() {
        return books.size();
    }

    /** title нэртэй эхний ном; олдохгүй бол null. */
    public Book findByTitle(String title) {
        if (title == null) {
            return null;
        }
        for (Book book : books) {
            if (book != null && title.equals(book.getTitle())) {
                return book;
            }
        }
        return null;
    }

    /** Бүх ном (шинэ жагсаалт: дотоод жагсаалтыг гадагш өгөхгүй). */
    public ArrayList<Book> findAll() {
        return new ArrayList<>(books);
    }
}
