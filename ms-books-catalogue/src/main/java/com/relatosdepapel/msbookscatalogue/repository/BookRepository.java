package com.relatosdepapel.msbookscatalogue.repository;

import com.relatosdepapel.msbookscatalogue.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByAuthorContainingIgnoreCase(String author);
    List<Book> findByCategoryIgnoreCase(String category);
    List<Book> findByIsbn(String isbn);
    List<Book> findByRatingGreaterThanEqual(Integer rating);
    List<Book> findByPublicationDateBetween(LocalDate startDate, LocalDate endDate);
    List<Book> findByVisible(boolean visible);

    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrCategoryIgnoreCaseAndVisible(
            String title, String author, String category, boolean visible);
}
