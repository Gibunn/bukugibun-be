package id.gibun.bukugibun.users.dtos;

import id.gibun.bukugibun.users.entities.UserEntity;

import java.util.UUID;

public class UserResponseDataDto {
    private final UUID id;
    private final String username;
    private final String email;

    public UserResponseDataDto(UUID id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    public static UserResponseDataDto from(UserEntity user) {
        return new UserResponseDataDto(user.getId(), user.getUsername(), user.getEmail());
    }

    public UUID getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
}
