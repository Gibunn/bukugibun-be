package id.gibun.bukugibun.books.controllers;

import jakarta.validation.Valid;
import id.gibun.bukugibun.books.dtos.BookRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;
import id.gibun.bukugibun.books.interfaces.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public BookEntity addBook(@Valid @RequestBody BookRequestDto request) {
        return service.addBook(request);
    }

    @GetMapping
    public List<BookEntity> getAllBooks() {
        return service.getAllBooks();
    }
}
