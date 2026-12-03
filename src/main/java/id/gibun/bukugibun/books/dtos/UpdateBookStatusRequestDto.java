package id.gibun.bukugibun.books.dtos;

import java.util.UUID;

public class UpdateBookStatusRequestDto {
    private UUID id;
    private String status;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
