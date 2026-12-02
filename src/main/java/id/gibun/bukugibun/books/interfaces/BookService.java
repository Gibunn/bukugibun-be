package id.gibun.bukugibun.books.interfaces;

import id.gibun.bukugibun.books.dtos.BookRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;

import java.util.List;

public interface BookService {
    BookEntity addBook(BookRequestDto book);
    List<BookEntity> getAllBooks();
}
