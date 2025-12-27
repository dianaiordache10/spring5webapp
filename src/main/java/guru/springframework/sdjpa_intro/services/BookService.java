package guru.springframework.sdjpa_intro.services;

import guru.springframework.sdjpa_intro.domain.Book;
import guru.springframework.sdjpa_intro.repositories.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for managing Book entities.
 * Provides business logic operations for book management.
 */
@Service
public class BookService {

    private final BookRepository bookRepository;

    /**
     * Constructs a BookService with the specified repository.
     *
     * @param bookRepository the repository for book data access
     */
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Finds all books published by the specified publisher.
     *
     * @param publisher the publisher name to filter by
     * @return a list of books from the specified publisher
     */
    public List<Book> findBooksByPublisher(String publisher) {
        return bookRepository.findAll()
                .stream()
                .filter(book -> publisher.equals(book.getPublisher()))
                .toList();
    }

    /**
     * Adds a new book if the ISBN is unique.
     * Business logic validation to ensure no duplicate ISBNs exist.
     *
     * @param book the book to add
     * @return the saved book
     * @throws IllegalArgumentException if a book with the same ISBN already exists
     */
    public Book addBookIfIsbnUnique(Book book) {
        Optional<Book> existing = bookRepository.findByIsbn(book.getIsbn());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Book with ISBN '" + book.getIsbn() + "' already exists");
        }
        return bookRepository.save(book);
    }

    /**
     * Deletes the book with the given identifier.
     *
     * @param id the identifier of the book to delete
     */
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }

    // Get all books
    public List<Book> getAllBooks() {
        // return in the order of their titles,
        // and if it is the same title in the ascending order by publisher

        return bookRepository.findAll()
                .stream()
                .sorted((b1, b2) -> {
                    int titleCompare = b1.getTitle().compareTo(b2.getTitle());
                    if (titleCompare != 0) {
                        return titleCompare;
                    } else {
                        return b1.getPublisher().compareTo(b2.getPublisher());
                    }
                })
                .toList();

    }

}
