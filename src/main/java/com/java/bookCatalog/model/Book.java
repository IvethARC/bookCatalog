package com.java.bookCatalog.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "books",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"title", "author"})}
)
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private Integer publicationYear;
    private String language;
    private Integer downloadCount;

    // Muchos libros pertenecen a un autor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Author author;

    public Book() {}

    public Book(String title,
                Integer publicationYear,
                String language,
                Integer downloadCount) {
        this.title = title;
        this.publicationYear = publicationYear;
        this.language = language;
        this.downloadCount = downloadCount;
    }

    // Getters y setters
    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Integer getPublicationYear() {
        return publicationYear;
    }
    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }
    public String getLanguage() {
        return language;
    }
    public void setLanguage(String language) {
        this.language = language;
    }
    public Integer getDownloadCount() {
        return downloadCount;
    }
    public void setDownloadCount(Integer downloadCount) {
        this.downloadCount = downloadCount;
    }


    public Author getAuthor() {
        return author;
    }
    public void setAuthor(Author author) {
        this.author = author;
    }
}