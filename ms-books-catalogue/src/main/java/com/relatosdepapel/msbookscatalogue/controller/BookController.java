package com.relatosdepapel.msbookscatalogue.controller;

import com.relatosdepapel.msbookscatalogue.model.Book;
import com.relatosdepapel.msbookscatalogue.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.Getter;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @Getter
    public static class BookDTO {
        private Long id;
        private String title;
        private String author;
        private String category;
        private String isbn;
        private Integer rating;
        private Boolean visible;
        private double price;

        public BookDTO(Book book) {
            this.id = book.getId();
            this.title = book.getTitle();
            this.author = book.getAuthor();
            this.category = book.getCategory();
            this.isbn = book.getIsbn();
            this.rating = book.getRating();
            this.visible = book.isVisible();
            this.price = book.getPrice();
        }
    }

    @GetMapping
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(BookDTO::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        Optional<Book> book = bookRepository.findById(id);
        if (book.isPresent()) {
            return ResponseEntity.ok(new BookDTO(book.get()));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PostMapping
    public ResponseEntity<BookDTO> createBook(@RequestBody Book book) {
        Book savedBook = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(new BookDTO(savedBook));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id, @RequestBody Book updatedBook) {
        return bookRepository.findById(id).map(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setPublicationDate(updatedBook.getPublicationDate());
            book.setCategory(updatedBook.getCategory());
            book.setIsbn(updatedBook.getIsbn());
            book.setRating(updatedBook.getRating());
            book.setVisible(updatedBook.isVisible());
            book.setPrice(updatedBook.getPrice());
            Book savedBook = bookRepository.save(book);
            return ResponseEntity.ok(new BookDTO(savedBook));
        }).orElseGet(() -> {
            updatedBook.setId(id);
            Book savedBook = bookRepository.save(updatedBook);
            return ResponseEntity.status(HttpStatus.CREATED).body(new BookDTO(savedBook));
        });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<BookDTO>> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) Integer minRating,
            @RequestParam(required = false) Boolean visible) {

        List<Book> books;

        if (title != null || author != null || category != null) {
            books = bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrCategoryIgnoreCaseAndVisible(
                    title, author, category, (visible != null ? visible : true)
            );
        } else if (isbn != null) {
            books = bookRepository.findByIsbn(isbn);
        } else if (minRating != null) {
            books = bookRepository.findByRatingGreaterThanEqual(minRating);
        } else if (visible != null) {
            books = bookRepository.findByVisible(visible);
        } else {
            books = bookRepository.findByVisible(true);
        }

        List<BookDTO> bookDTOs = books.stream()
                .map(BookDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(bookDTOs);
    }
}
