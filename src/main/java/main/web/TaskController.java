package main.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import main.services.TaskService;
import main.web.dtos.CreateTaskRequest;
import main.web.dtos.TaskDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @PostMapping
    public TaskDTO create(@PathVariable("userId") Long userId,
                                          @Valid @RequestBody CreateTaskRequest request) {
        return taskService.createTask(userId, request);
    }

    @GetMapping
    public List<TaskDTO> getAll(@PathVariable Long userId) {
        return taskService.getTasksByUser(userId);
    }

    @PatchMapping("/{taskId}")
    public TaskDTO update(@PathVariable Long taskId,
                          @RequestParam boolean completed, @PathVariable String userId) {
        return taskService.updateTask(taskId, completed);
    }

    @DeleteMapping("/{taskId}")
    public void delete(@PathVariable Long taskId, @PathVariable String userId) {
        taskService.deleteTask(taskId);
    }
}
