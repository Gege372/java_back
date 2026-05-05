package ge.ibsu.demo.repositories;

import ge.ibsu.demo.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Q4 – Returns all books where stock is critically low (< 5).
     */
    @Query("SELECT b FROM Book b WHERE b.stock < 5")
    List<Book> findLowStockBooks();
}
