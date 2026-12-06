package id.gibun.bukugibun.books.services;

import jakarta.persistence.EntityManager;
import org.springframework.http.HttpStatus;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.http.ResponseEntity;
import id.gibun.bukugibun.books.dtos.BookResponseDto;
import id.gibun.bukugibun.books.dtos.BookRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;
import id.gibun.bukugibun.books.interfaces.BookService;
import id.gibun.bukugibun.books.repository.BookRepository;
import org.springframework.transaction.annotation.Transactional;
import id.gibun.bukugibun.books.dtos.UpdateBookStatusRequestDto;
import id.gibun.bukugibun.books.dtos.UpdateBookProgressRequestDto;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

@Service
public class BookImplService implements BookService {

    private final BookRepository bookRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public BookImplService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public ResponseEntity<BookResponseDto<BookEntity>> addBook(BookRequestDto request) {
        BookEntity body = new BookEntity();

        body.setProgressPage(0);
        body.setId(UUID.randomUUID());
        body.setStatus("Ingin dibaca");
        body.setNotes(request.getNotes());
        body.setTitle(request.getTitle());
        body.setAuthor(request.getAuthor());
        body.setFormat(request.getFormat());
        body.setTotalPage(request.getTotalPage());

        BookResponseDto<BookEntity> response = new BookResponseDto<>(
                        "Success",
                        "Berhasil membuat buku",
                        bookRepository.save(body)
                );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<BookResponseDto<List<BookEntity>>> getAllBooks(String status) {
        BookResponseDto<List<BookEntity>> response;

        if (status != null) {
            response = new BookResponseDto<>(
                    "Success",
                    "Berhasil mengambil buku berdasarkan query parameter",
                    bookRepository.findByStatus(status)
            );

            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        response = new BookResponseDto<>(
                "Success",
                "Berhasil mengambil buku",
                bookRepository.findAll()
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<BookResponseDto<Optional<BookEntity>>> getBookById(UUID id) {
        BookResponseDto<Optional<BookEntity>> response;

        response = new BookResponseDto<>(
                "Success",
                "Berhasil mengambil buku berdasarkan id " + id,
                bookRepository.findById(id)
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public BookEntity updateBook(BookRequestDto request) {
        BookEntity findBookById = bookRepository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan"));

        findBookById.setTitle(request.getTitle());
        findBookById.setAuthor(request.getAuthor());
        findBookById.setFormat(request.getFormat());
        findBookById.setTotalPage(request.getTotalPage());

        return bookRepository.save(findBookById);
    }

    @Override
    public String deleteBook(UUID id) {
        BookEntity findBookById = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan"));

        bookRepository.delete(findBookById);

        return "Buku berhasil di hapus";
    }

    @Override
    public ResponseEntity<BookResponseDto<BookEntity>> updateBookStatus(UpdateBookStatusRequestDto data) {
        BookEntity findBookById = bookRepository.findById(data.getId())
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan"));

        findBookById.setStatus(data.getStatus());

        BookResponseDto<BookEntity> response = new BookResponseDto<>(
                "Success",
                "Berhasil update status buku",
                bookRepository.save(findBookById)
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    @Transactional
    public ResponseEntity<BookResponseDto<BookEntity>> updateBookProgress(UpdateBookProgressRequestDto data) {
        BookEntity findByBookId = bookRepository.findById(data.getId())
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan"));

        BookEntity saved;

        if (data.getIncrease() > 0) {
            if (findByBookId.getProgressPage() == findByBookId.getTotalPage()) {
                BookResponseDto<BookEntity> response = new BookResponseDto<>(
                        "Success",
                        "Halaman sudah habis",
                        findByBookId
                );

                return new ResponseEntity<>(response, HttpStatus.OK);
            }

            findByBookId.setProgressPage(findByBookId.getProgressPage() + data.getIncrease());

            if (findByBookId.getProgressPage() == findByBookId.getTotalPage()) {
                findByBookId.setStatus("Selesai");
            } else {
                findByBookId.setStatus("Dibaca");
            }

            saved = bookRepository.saveAndFlush(findByBookId);
            entityManager.refresh(saved);

            BookResponseDto<BookEntity> response = new BookResponseDto<>(
                    "Success",
                    "Berhasil update progress buku",
                    saved
            );

            return new ResponseEntity<>(response, HttpStatus.OK);

        } else if (data.getDecrease() >= 0) {
            findByBookId.setProgressPage(Math.max(findByBookId.getProgressPage() - data.getDecrease(), 0));

            if (findByBookId.getProgressPage() < findByBookId.getTotalPage()) {
                if (findByBookId.getStatus().equals("Selesai") || findByBookId.getProgressPage() != 0) {
                    findByBookId.setStatus("Dibaca");
                } else {
                    findByBookId.setStatus("Ingin dibaca");
                }

                saved = bookRepository.saveAndFlush(findByBookId);
                entityManager.refresh(saved);

                BookResponseDto<BookEntity> response = new BookResponseDto<>(
                        "Success",
                        "Berhasil update progress buku",
                        saved
                );

                return new ResponseEntity<>(response, HttpStatus.OK);
            }
        }

        BookResponseDto<BookEntity> response = new BookResponseDto<>(
                "Success",
                "Berhasil update progress buku",
                findByBookId
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
