package main.services;

import lombok.RequiredArgsConstructor;
import main.entities.Task;
import main.entities.User;
import main.repository.TaskRepository;
import main.repository.UserRepository;
import main.web.dtos.CreateTaskRequest;
import main.web.dtos.TaskDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskDTO createTask(Long userId, CreateTaskRequest request) {
        User user=userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task task=new Task();
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setUser(user);

        taskRepository.save(task);

        return toDTO(task);
    }

    public List<TaskDTO> getTasksByUser(Long userId) {
        return taskRepository.findByUserId(userId)
                .stream().map(this::toDTO).toList();
    }

    public TaskDTO updateTask(Long taskId,boolean completed) {
        Task task=taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        task.setCompleted(completed);

        return toDTO(taskRepository.save(task));
    }

    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }

    private TaskDTO toDTO(Task task) {
        return new TaskDTO(task.getId(),task.getTitle(),task.getDescription(),task.isCompleted());
    }
}
