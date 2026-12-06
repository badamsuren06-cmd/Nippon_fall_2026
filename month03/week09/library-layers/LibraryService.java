/**
 * LibraryService — Service: номын сангийн дүрэм (зээлэх, буцаах).
 * Номуудыг өөрөө хадгалахгүй, BookRepository-оос асууна.
 */
import java.util.List;

public class LibraryService {
    private BookRepository repository;

    /** repository-гоор ажилладаг үйлчилгээ. */
    public LibraryService(BookRepository bookRepository) {
        repository = bookRepository;
    }

    /**
     * title нэртэй номыг зээлнэ; олдсон бөгөөд зээлээгүй бол зээлээд true.
     */
    public boolean borrow(String title) {
        if (title == null || repository == null) {
            return false;
        }
        Book book = repository.findByTitle(title);
        if (book == null || book.isBorrowed()) {
            return false;
        }
        book.setBorrowed(true);
        return true;
    }

    /**
     * title нэртэй номыг буцаана; олдсон бөгөөд зээлсэн бол буцаагаад true.
     */
    public boolean returnBook(String title) {
        if (title == null || repository == null) {
            return false;
        }
        Book book = repository.findByTitle(title);
        if (book == null || !book.isBorrowed()) {
            return false;
        }
        book.setBorrowed(false);
        return true;
    }

    /**
     * Зээлээгүй (байгаа) номын тоо.
     */
    public int countAvailable() {
        if (repository == null) {
            return 0;
        }
        int count = 0;
        List<Book> books = repository.findAll();
        if (books == null) {
            return 0;
        }
        for (Book book : books) {
            if (book != null && !book.isBorrowed()) {
                count = count + 1;
            }
        }
        return count;
    }
}
