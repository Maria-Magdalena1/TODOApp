package main.web.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(@NotBlank String username,@NotBlank @Size(min=6) String password) {
}
