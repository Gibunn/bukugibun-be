package id.gibun.bukugibun.books.entities;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import org.hibernate.annotations.Formula;

import java.util.UUID;

@Entity
@Table(name = "book")
public class BookEntity {
    @Id
    @Column(name = "id", columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;
    @Column(name = "title", nullable = false)
    private String title;
    @Column(name = "author", nullable = false)
    private String author;
    @Column(name = "totalpage")
    private int totalPage;
    @Column(name = "format", nullable = false)
    private String format;
    @Column(name = "notes")
    private String notes;
    @Column(name = "progresspage")
    private int progressPage;
    @Column(name = "status")
    private String status;
    @Formula("ROUND(progresspage * 100.0 / NULLIF (totalpage, 0), 2)")
    private Double readPercentage;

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

    public int getProgressPage() { return progressPage; }
    public void setProgressPage(int progressPage) { this.progressPage = progressPage; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getReadPercentage() { return readPercentage; }
    public void setReadPercentage(Double readPercentage) { this.readPercentage = readPercentage; }
}
