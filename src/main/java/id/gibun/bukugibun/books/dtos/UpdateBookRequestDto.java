package id.gibun.bukugibun.books.dtos;

import java.util.UUID;

public class UpdateBookRequestDto {
    private UUID id;
    private String title;
    private String author;
    private int totalPage;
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
