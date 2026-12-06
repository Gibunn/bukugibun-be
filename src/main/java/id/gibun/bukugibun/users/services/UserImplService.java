package id.gibun.bukugibun.users.services;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.http.ResponseEntity;
import id.gibun.bukugibun.users.entities.UserEntity;
import id.gibun.bukugibun.users.dtos.UserResponseDto;
import id.gibun.bukugibun.users.interfaces.UserService;
import id.gibun.bukugibun.users.dtos.UserResponseDataDto;
import id.gibun.bukugibun.users.repositories.UserRepository;

import java.util.List;
import java.util.UUID;

@Service
public class UserImplService implements UserService {
    private final UserRepository userRepository;

    public UserImplService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public ResponseEntity<UserResponseDto<List<UserResponseDataDto>>> getAllUsers() {
        List<UserEntity> users = userRepository.findAll();

        List<UserResponseDataDto> userResponseData = users.stream().map(UserResponseDataDto::from).toList();

        UserResponseDto<List<UserResponseDataDto>> response = new UserResponseDto<>(
                "Success",
                "Sukses mendapatkan semua data user",
                userResponseData
                );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<UserResponseDto<UserResponseDataDto>> getUserById(UUID id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));

        UserResponseDataDto userResponseData = UserResponseDataDto.from(user);

        UserResponseDto<UserResponseDataDto> response = new UserResponseDto<>(
                "Success",
                "Sukses mendapatkan data user",
                userResponseData
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
