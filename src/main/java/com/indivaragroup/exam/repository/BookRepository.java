package com.indivaragroup.exam.repository;

import com.indivaragroup.exam.model.Book;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {

    private final List<Book> books = new ArrayList<>();

    @PostConstruct
    public void initializeRepository() {
        System.out.println("[Lifecycle] BookRepository initialized and ready.");
    }

    public void save(Book book) {
        books.add(book);
    }

    public List<Book> findAll() {
        return books;
    }

    public Optional<Book> findById(String id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    @PreDestroy
    public void cleanupRepository() {
        System.out.println("[Lifecycle] BookRepository is cleaning up resources before shutdown.");
    }
}
