package id.gibun.bukugibun.books.controllers;

import id.gibun.bukugibun.books.dtos.UpdateBookRequestDto;
import jakarta.validation.Valid;
import id.gibun.bukugibun.books.dtos.CreateBookRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;
import id.gibun.bukugibun.books.interfaces.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/books")
public class BookController {
    BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public BookEntity addBook(@Valid @RequestBody CreateBookRequestDto request) { return service.addBook(request); }
    @GetMapping
    public List<BookEntity> getAllBooks() {
        return service.getAllBooks();
    }
    @GetMapping("/{id}")
    public Optional<BookEntity> getBookById(@PathVariable UUID id) { return service.getBookById(id); }
    @PutMapping("/{id}")
    public BookEntity updateBook(@PathVariable UUID id, @Valid @RequestBody UpdateBookRequestDto request) {
        request.setId(id);
        return service.updateBook(request);
    }
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable UUID id) {
        return service.deleteBook(id);
    }
}
