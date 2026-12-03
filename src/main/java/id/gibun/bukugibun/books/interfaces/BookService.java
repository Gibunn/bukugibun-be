package id.gibun.bukugibun.books.interfaces;

import id.gibun.bukugibun.books.dtos.CreateBookRequestDto;
import id.gibun.bukugibun.books.dtos.UpdateBookRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookService {
    BookEntity addBook(CreateBookRequestDto book);
    List<BookEntity> getAllBooks();
    Optional<BookEntity> getBookById(UUID id);
    BookEntity updateBook(UpdateBookRequestDto book);
    String deleteBook(UUID id);
}
