package com.java.bookCatalog.services;

import com.java.bookCatalog.model.Author;
import com.java.bookCatalog.model.Book;
import com.java.bookCatalog.repository.AuthorRepository;
import com.java.bookCatalog.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final ApiService apiService;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, ApiService apiService) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.apiService = apiService;
    }

    // Buscar libro primero en BD, si no existe consulta API y guarda
    public Optional<Book> searchBookByTitle(String title) {
        return bookRepository.findByTitleWithAuthor(title)
                .or(() -> {
                    Optional<Book> apiBook = apiService.searchBookByTitle(title);
                    return apiBook.map(this::saveBookIfNotExists);
                });
    }

    // Guarda un libro si no existe
    private Book saveBookIfNotExists(Book book) {
        Author author = authorRepository.findByName(book.getAuthor().getName())
                .orElseGet(() -> authorRepository.save(book.getAuthor()));
// Verificar si ya existe el libro con ese título y autor
        return bookRepository.findByTitleWithAuthor(book.getTitle())
                .filter(b -> b.getAuthor().getId().equals(author.getId()))
                .orElseGet(() -> {
                    book.setAuthor(author);
                    return bookRepository.save(book);
                });
    }

    public List<Book> listBooks() {
        return bookRepository.findAll();
    }

    public List<Author> listAuthors() {
        return authorRepository.findAll();
    }

    public List<Author> listLivingAuthorsByYear(int year) {
        return authorRepository.findAll().stream()
                .filter(a -> a.getBirthYear() != null && a.getBirthYear() <= year
                        && (a.getDeathYear() == null || a.getDeathYear() >= year))
                .toList();
    }

    public List<Book> listBooksByLanguage(String lang) {
        return bookRepository.findAll().stream()
                .filter(b -> lang.equalsIgnoreCase(b.getLanguage()))
                .toList();
    }

    public List<Book> findBooksByLanguage(String language) {
        return bookRepository.findByLanguage(language);
    }

}
