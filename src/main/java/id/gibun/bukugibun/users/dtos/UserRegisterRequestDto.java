package id.gibun.bukugibun.users.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserRegisterRequestDto {
    @NotNull
    String username;
    @NotNull
    String email;
    @NotNull
    @Size(min = 8, message = "Password minimal 8 karakter")
    String password;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setpassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
