package id.gibun.bukugibun.books.services;

import id.gibun.bukugibun.books.dtos.UpdateBookRequestDto;
import org.springframework.stereotype.Service;
import id.gibun.bukugibun.books.dtos.CreateBookRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;
import id.gibun.bukugibun.books.interfaces.BookService;
import id.gibun.bukugibun.books.repository.BookRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BookImplService implements BookService {

    BookRepository bookRepository;

    public BookImplService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public BookEntity addBook(CreateBookRequestDto request) {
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
    @Override
    public Optional<BookEntity> getBookById(UUID id) { return bookRepository.findById(id); }
    @Override
    public BookEntity updateBook(UpdateBookRequestDto request) {
        BookEntity findBook = bookRepository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan"));

        findBook.setTitle(request.getTitle());
        findBook.setAuthor(request.getAuthor());
        findBook.setTotalPage(request.getTotalPage());
        findBook.setFormat(request.getFormat());

        return bookRepository.save(findBook);
    }
    @Override
    public String deleteBook(UUID id) {
        BookEntity findBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan"));

        bookRepository.delete(findBook);

        return "Buku berhasil di hapus";
    }
}
