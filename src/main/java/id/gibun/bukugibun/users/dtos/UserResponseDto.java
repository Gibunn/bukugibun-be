package id.gibun.bukugibun.users.dtos;

import id.gibun.bukugibun.lib.ResponseDto;

import java.util.UUID;

public class UserResponseDto<T> extends ResponseDto<T> {

    private UUID id;
    private String username;
    private String email;

    public UserResponseDto(String status, String message, T data) {
        super(status, message, data);
    }
}
