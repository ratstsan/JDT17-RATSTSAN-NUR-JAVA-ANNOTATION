package com.indivaragroup.exam.service;

import com.indivaragroup.exam.model.Book;
import com.indivaragroup.exam.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public void addBook(Book book) {
        if (book.getId() == null || book.getTitle() == null || book.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Book ID and Title cannot be empty!");
        }
        bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(String id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book with ID " + id + " not found!"));
    }
}
