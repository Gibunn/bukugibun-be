package id.gibun.bukugibun.books.dtos;

import java.util.UUID;

public class UpdateBookProgressRequestDto {
    private UUID id;
    private int increase;
    private int decrease;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public int getIncrease() { return increase; }
    public void setIncrease(int increase) { this.increase = increase; }

    public int getDecrease() { return decrease; }
    public void setDecrease(int decrease) { this.decrease = decrease; }
}
