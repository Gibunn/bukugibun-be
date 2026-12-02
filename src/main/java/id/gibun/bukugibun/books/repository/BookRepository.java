package id.gibun.bukugibun.books.repository;

import id.gibun.bukugibun.books.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BookRepository extends JpaRepository<BookEntity, UUID> { }
