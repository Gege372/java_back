package ge.ibsu.demo.services;

import ge.ibsu.demo.entities.Book;
import ge.ibsu.demo.repositories.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Q4 – Service layer for Book operations with transactional validation.
 */
@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Saves a new book after validating:
     *  - stock must be greater than 0
     *  - price must not be negative
     * @Transactional ensures the DB operation is rolled back if validation fails.
     */
    @Transactional
    public Book saveBook(Book book) {
        if (book.getStock() == null || book.getStock() <= 0) {
            throw new IllegalArgumentException("STOCK_MUST_BE_GREATER_THAN_ZERO");
        }
        if (book.getPrice() == null || book.getPrice() < 0) {
            throw new IllegalArgumentException("PRICE_CANNOT_BE_NEGATIVE");
        }
        return bookRepository.save(book);
    }

    /**
     * Returns all books with stock < 5 (low stock warning).
     */
    public List<Book> getLowStockBooks() {
        return bookRepository.findLowStockBooks();
    }
}
