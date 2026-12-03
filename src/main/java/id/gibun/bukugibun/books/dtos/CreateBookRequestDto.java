package id.gibun.bukugibun.books.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public class CreateBookRequestDto {

    private UUID id;
    @NotBlank(message = "Judul buku tidak boleh kosong")
    @Size(max = 255, message = "Judul buku maksimal 255 karakter")
    private String title;
    @NotBlank(message = "Nama penulis tidak boleh kosong")
    @Size(max = 255, message = "Nama penulis maksimal 255 karakter")
    private String author;
    private int totalPage;
    @NotBlank(message = "Format tidak boleh kosong")
    @Size(max = 255, message = "Format maksimal 255 karakter")
    private String format;
    private String notes;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getTotalPage() { return totalPage; }
    public void setTotalPage(int totalPage) { this.totalPage = totalPage; }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
