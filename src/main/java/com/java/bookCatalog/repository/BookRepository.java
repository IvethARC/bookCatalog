package com.java.bookCatalog.repository;

import com.java.bookCatalog.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b FROM Book b JOIN FETCH b.author WHERE b.title = :title")
    Optional<Book> findByTitleWithAuthor(@Param("title") String title);

    List<Book> findByLanguage(String language);
}

