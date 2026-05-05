package ge.ibsu.demo.controllers;

import ge.ibsu.demo.entities.Book;
import ge.ibsu.demo.services.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Q4 – REST controller for Book operations.
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * POST /api/books
     * Saves a new book. Returns 400 if stock <= 0 or price is negative.
     *
     * Request body example:
     * { "title": "Clean Code", "author": "Robert Martin", "price": 29.99, "stock": 10 }
     */
    @PostMapping
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        try {
            Book saved = bookService.saveBook(book);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET /api/books/low-stock
     * Returns all books where stock < 5.
     */
    @GetMapping("/low-stock")
    public List<Book> getLowStockBooks() {
        return bookService.getLowStockBooks();
    }
}
