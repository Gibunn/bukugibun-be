package id.gibun.bukugibun.books.interfaces;

import id.gibun.bukugibun.books.dtos.BookRequestDto;
import id.gibun.bukugibun.books.dtos.ResponseDto;
import id.gibun.bukugibun.books.entities.BookEntity;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookService {
    ResponseEntity<ResponseDto<BookEntity>> addBook(BookRequestDto book);
    List<BookEntity> getAllBooks();
    Optional<BookEntity> getBookById(UUID id);
    BookEntity updateBook(BookRequestDto book);
    String deleteBook(UUID id);
}
