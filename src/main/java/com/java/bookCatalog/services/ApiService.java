package com.java.bookCatalog.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.bookCatalog.model.Author;
import com.java.bookCatalog.model.Book;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
public class ApiService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public ApiService(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    // Buscar libro por título en Gutendex
    public Optional<Book> searchBookByTitle(String title) {
        String url = "https://gutendex.com/books/?search=" + title.replace(" ", "%20");

        try {
            String response = restTemplate.getForObject(url, String.class);
            JsonNode root = objectMapper.readTree(response);

            if (root.path("results").isEmpty()) {
                return Optional.empty();
            }

            JsonNode first = root.path("results").get(0);
            String bookTitle = first.path("title").asText();

            // idioma (tomamos el primero)
            String language = first.has("languages") && first.path("languages").size() > 0
                    ? normalizeLanguage(first.path("languages").get(0).asText())
                    : "unknown";

            Integer year = null;
            if (first.has("authors") && first.path("authors").size() > 0) {
                JsonNode a = first.path("authors").get(0);
                if (a.has("birth_year")) {
                    year = a.get("birth_year").asInt() + 30; // aprox publicación
                }
            }

            // número de descargas
            int downloads = first.has("download_count") ? first.path("download_count").asInt() : 0;



            Book book = new Book(bookTitle, year, language, downloads);

            if (first.has("authors") && first.path("authors").size() > 0) {
                JsonNode a = first.path("authors").get(0);
                Author author = new Author(
                        a.path("name").asText(),
                        a.has("birth_year") ? a.path("birth_year").asInt() : null,
                        a.has("death_year") ? a.path("death_year").asInt() : null
                );
                book.setAuthor(author);
            }

            return Optional.of(book);

        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    // Normaliza códigos de idioma (Gutendex usa "en", "es", etc.)
    private String normalizeLanguage(String lang) {
        return switch (lang) {
            case "en" -> "eng";
            case "es" -> "spa";
            case "fr" -> "fra";
            default -> lang;
        };
    }
}
