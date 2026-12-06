package id.gibun.bukugibun.users.interfaces;

import id.gibun.bukugibun.users.dtos.UserResponseDataDto;
import id.gibun.bukugibun.users.dtos.UserResponseDto;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

public interface UserService {
    ResponseEntity<UserResponseDto<List<UserResponseDataDto>>> getAllUsers();
    ResponseEntity<UserResponseDto<UserResponseDataDto>> getUserById(UUID id);
}
