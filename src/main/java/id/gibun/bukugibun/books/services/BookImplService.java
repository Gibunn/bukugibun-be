package id.gibun.bukugibun.books.services;

import org.springframework.stereotype.Service;
import id.gibun.bukugibun.books.dtos.BookRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;
import id.gibun.bukugibun.books.interfaces.BookService;
import id.gibun.bukugibun.books.repository.BookRepository;

import java.util.List;
import java.util.UUID;

@Service
public class BookImplService implements BookService {

    BookRepository bookRepository;

    public BookImplService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public BookEntity addBook(BookRequestDto request) {
        BookEntity body = new BookEntity();

        body.setId(UUID.randomUUID());
        body.setTitle(request.getTitle());
        body.setAuthor(request.getAuthor());
        body.setFormat(request.getFormat());
        body.setTotalPage(request.getTotalPage());
        body.setNotes(request.getNotes());
        body.setProgressPage(0);
        body.setStatus("Ingin dibaca");

        return bookRepository.save(body);
    }

    @Override
    public List<BookEntity> getAllBooks() {
        return bookRepository.findAll();
    }
}
