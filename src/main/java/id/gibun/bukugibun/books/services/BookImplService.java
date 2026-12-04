package id.gibun.bukugibun.books.services;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.http.ResponseEntity;
import id.gibun.bukugibun.books.dtos.ResponseDto;
import id.gibun.bukugibun.books.dtos.BookRequestDto;
import id.gibun.bukugibun.books.entities.BookEntity;
import id.gibun.bukugibun.books.interfaces.BookService;
import id.gibun.bukugibun.books.repository.BookRepository;
import id.gibun.bukugibun.books.dtos.UpdateBookStatusRequestDto;
import id.gibun.bukugibun.books.dtos.UpdateBookProgressRequestDto;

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
    public ResponseEntity<ResponseDto<BookEntity>> addBook(BookRequestDto request) {
        BookEntity body = new BookEntity();

        body.setProgressPage(0);
        body.setId(UUID.randomUUID());
        body.setStatus("Ingin dibaca");
        body.setNotes(request.getNotes());
        body.setTitle(request.getTitle());
        body.setAuthor(request.getAuthor());
        body.setFormat(request.getFormat());
        body.setTotalPage(request.getTotalPage());

        ResponseDto<BookEntity> response = new ResponseDto<>(
                        "Success",
                        "Berhasil membuat buku",
                        bookRepository.save(body)
                );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ResponseDto<List<BookEntity>>> getAllBooks(String status) {
        ResponseDto<List<BookEntity>> response;

        if (status != null) {
            response = new ResponseDto<>(
                    "Success",
                    "Berhasil mengambil buku berdasarkan query parameter",
                    bookRepository.findByStatus(status)
            );

            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        response = new ResponseDto<>(
                "Success",
                "Berhasil mengambil buku",
                bookRepository.findAll()
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public Optional<BookEntity> getBookById(UUID id) { return bookRepository.findById(id); }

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
    public ResponseEntity<ResponseDto<BookEntity>> updateBookStatus(UpdateBookStatusRequestDto data) {
        BookEntity findBookById = bookRepository.findById(data.getId())
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan"));

        findBookById.setStatus(data.getStatus());

        ResponseDto<BookEntity> response = new ResponseDto<>(
                "Success",
                "Berhasil update status buku",
                bookRepository.save(findBookById)
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseDto<BookEntity>> updateBookProgress(UpdateBookProgressRequestDto data) {
        BookEntity findByBookId = bookRepository.findById(data.getId())
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan"));

        if (data.getIncrease() > 0) {
            if (findByBookId.getProgressPage() == findByBookId.getTotalPage()) {
                ResponseDto<BookEntity> response = new ResponseDto<>(
                        "Success",
                        "Halaman sudah habis",
                        bookRepository.save(findByBookId)
                );

                return new ResponseEntity<>(response, HttpStatus.OK);
            }

            findByBookId.setProgressPage(findByBookId.getProgressPage() + data.getIncrease());

            if (findByBookId.getProgressPage() == findByBookId.getTotalPage()) {
                findByBookId.setStatus("Selesai");
            } else {
                findByBookId.setStatus("Dibaca");
            }

            ResponseDto<BookEntity> response = new ResponseDto<>(
                    "Success",
                    "Berhasil update progress buku",
                    bookRepository.save(findByBookId)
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

                ResponseDto<BookEntity> response = new ResponseDto<>(
                        "Success",
                        "Berhasil update progress buku",
                        bookRepository.save(findByBookId)
                );

                return new ResponseEntity<>(response, HttpStatus.OK);
            }
        }

        ResponseDto<BookEntity> response = new ResponseDto<>(
                "Success",
                "Berhasil update progress buku",
                bookRepository.save(findByBookId)
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
