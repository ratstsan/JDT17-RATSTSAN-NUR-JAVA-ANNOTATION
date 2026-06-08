package com.indivaragroup.exam.runner;

import com.indivaragroup.exam.model.Book;
import com.indivaragroup.exam.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LibraryRunner implements CommandLineRunner {

    private final BookService bookService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Challenge final :");

        bookService.addBook(new Book("1", "Harry Potter"));
        bookService.addBook(new Book("2", "Percy Jackson"));
        bookService.addBook(new Book("3", "Sherlock Holmes"));

        Book foundBook = bookService.getBookById("2");
        System.out.println("Book by id : " + foundBook.getTitle());

        System.out.println("All Book");
        List<Book> allBooks = bookService.getAllBooks();
        for (Book book : allBooks) {
            System.out.println(book.getId() + ". " + book.getTitle());
        }
    }
}
