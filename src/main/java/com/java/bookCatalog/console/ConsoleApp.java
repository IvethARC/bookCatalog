package com.java.bookCatalog.console;

import com.java.bookCatalog.model.Book;
import com.java.bookCatalog.services.BookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class ConsoleApp implements CommandLineRunner {

    private final BookService bookService;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleApp(BookService bookService) {
        this.bookService = bookService;
    }

    @Override
    public void run(String... args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Catálogo de Libros ===");
            System.out.println("1. Buscar libro por título");
            System.out.println("2. Listar libros registrados");
            System.out.println("3. Listar autores");
            System.out.println("4. Listar autores vivos en un año");
            System.out.println("5. Listar libros por idioma");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            String input = scanner.nextLine();
            switch (input) {
                case "1" -> searchBook();
                case "2" -> listBooks();
                case "3" -> listAuthors();
                case "4" -> listLivingAuthors();
                case "5" -> listBooksByLanguage();
                case "0" -> {
                    running = false;
                    System.exit(0);
                }
                default -> {
                    // Intento de búsqueda directa
                    System.out.println("(modo rápido) buscando libro: " + input);
                    bookService.searchBookByTitle(input)
                            .ifPresentOrElse(book -> {
                                System.out.println("\n📖 Libro encontrado:");
                                System.out.println("Título: " + book.getTitle());
                                System.out.println("Autor: " + book.getAuthor().getName());
                                System.out.println("Idioma: " + book.getLanguage());
                                System.out.println("Descargas: " + book.getDownloadCount());
                            }, () -> System.out.println("❌ No se encontró ningún libro con ese título."));
                }
            }
        }
    }

    private void searchBook() {
        System.out.print("Ingrese el título del libro a buscar: ");
        String title = scanner.nextLine();

        bookService.searchBookByTitle(title)
                .ifPresentOrElse(book -> {
                    System.out.println("\n📖 Libro encontrado:");
                    System.out.println("Título: " + book.getTitle());
                    System.out.println("Autor: " + book.getAuthor().getName());
                    System.out.println("Idioma: " + book.getLanguage());
                    System.out.println("Descargas: " + book.getDownloadCount());
                }, () -> {
                    System.out.println("❌ No se encontró ningún libro con ese título.");
                });
    }

    private void listBooks() {
        bookService.listBooks().forEach(b ->
                System.out.println("- " + b.getTitle() + " (" + b.getLanguage() + ")")
        );
    }

    private void listAuthors() {
        bookService.listAuthors().forEach(a -> System.out.println("- " + a.getName()));
    }

    private void listLivingAuthors() {
        System.out.print("Ingrese año: ");
        int year = Integer.parseInt(scanner.nextLine());
        bookService.listLivingAuthorsByYear(year).forEach(a -> System.out.println("- " + a.getName()));
    }

    private void listBooksByLanguage() {
        System.out.print("Ingrese código de idioma (ej: eng, spa, fra): ");
        String lang = scanner.nextLine().trim();

        List<Book> books = bookService.findBooksByLanguage(lang);

        if (books.isEmpty()) {
            System.out.println("⚠️ No se encontraron libros en el idioma '" + lang + "'.");
        } else {
            System.out.println("\n📚 Libros en idioma " + lang + ":");
            books.forEach(b ->
                    System.out.println("- " + b.getTitle() + " (" + b.getAuthor().getName() + ")")
            );
        }
    }
}
