package az.developia.ecommers_Selcan.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDTO{

    @NotBlank
    @Size(min=3, max=50)
    private String username;

    @NotBlank
    @Size(min=8, max=30)
    @Pattern(
        regexp="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).+$",
        message="Password ən az 1 böyük, 1 kiçik hərf, 1 rəqəm və 1 xüsusi simvol içerməlidir."
    )
    private String password;

     public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }
}
