package id.gibun.bukugibun.books.controllers;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import id.gibun.bukugibun.books.dtos.BookResponseDto;
import org.springframework.web.bind.annotation.*;
import id.gibun.bukugibun.books.dtos.BookRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;
import id.gibun.bukugibun.books.interfaces.BookService;
import id.gibun.bukugibun.books.dtos.UpdateBookStatusRequestDto;
import id.gibun.bukugibun.books.dtos.UpdateBookProgressRequestDto;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/books")
public class BookController {
    BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BookResponseDto<BookEntity>> addBook(@Valid @RequestBody BookRequestDto request) {
        return service.addBook(request);
    }

    @GetMapping
    public ResponseEntity<BookResponseDto<List<BookEntity>>> getAllBooks(@RequestParam(required = false) String status) {
        return service.getAllBooks(status);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto<Optional<BookEntity>>> getBookById(@PathVariable UUID id) {
        return service.getBookById(id);
    }

    @PutMapping("/{id}")
    public BookEntity updateBook(@PathVariable UUID id, @RequestBody BookRequestDto request) {
        request.setId(id);
        return service.updateBook(request);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable UUID id) {
        return service.deleteBook(id);
    }

    @PatchMapping("/status/{id}")
    public ResponseEntity<BookResponseDto<BookEntity>> updateBookStatus(
            @PathVariable UUID id,
            @RequestBody UpdateBookStatusRequestDto body
    ) {
      body.setId(id);
      return service.updateBookStatus(body);
    }

    @PatchMapping("/progress/{id}")
    public ResponseEntity<BookResponseDto<BookEntity>> updateBookProgress(
            @PathVariable UUID id,
            @RequestBody UpdateBookProgressRequestDto body
    ) {
        body.setId(id);
        return service.updateBookProgress(body);
    }

}
