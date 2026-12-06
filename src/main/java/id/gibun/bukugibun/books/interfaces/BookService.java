package id.gibun.bukugibun.books.interfaces;

import id.gibun.bukugibun.books.dtos.BookRequestDto;
import id.gibun.bukugibun.books.dtos.BookResponseDto;
import id.gibun.bukugibun.books.dtos.UpdateBookProgressRequestDto;
import id.gibun.bukugibun.books.dtos.UpdateBookStatusRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookService {
    ResponseEntity<BookResponseDto<BookEntity>> addBook(BookRequestDto book);
    ResponseEntity<BookResponseDto<List<BookEntity>>> getAllBooks(String status);
    ResponseEntity<BookResponseDto<Optional<BookEntity>>> getBookById(UUID id);
    BookEntity updateBook(BookRequestDto book);
    String deleteBook(UUID id);
    ResponseEntity<BookResponseDto<BookEntity>> updateBookStatus(UpdateBookStatusRequestDto data);
    ResponseEntity<BookResponseDto<BookEntity>> updateBookProgress(UpdateBookProgressRequestDto data);
}
