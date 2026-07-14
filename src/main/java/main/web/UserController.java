package main.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import main.services.UserService;
import main.web.dtos.CreateUserRequest;
import main.web.dtos.UserDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public UserDTO create(@Valid @RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping
    public List<UserDTO> getAll() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public UserDTO getOne(@PathVariable(name = "userId") Long userId) {
        return userService.getUser(userId);
    }

    @DeleteMapping("/{userId}")
    public void delete(@PathVariable(name = "userId") Long userId) {
        userService.deleteUser(userId);
    }

}
