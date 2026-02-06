package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Project;
import org.revature.project.miniproject.entity.Task;
import org.revature.project.miniproject.entity.User;
import org.revature.project.miniproject.enums.NotificationType;
import org.revature.project.miniproject.enums.ProjectStatus;
import org.revature.project.miniproject.enums.TaskStatus;
import org.revature.project.miniproject.enums.UserStatus;
import org.revature.project.miniproject.repository.ProjectRepository;
import org.revature.project.miniproject.repository.TaskRepository;
import org.revature.project.miniproject.repository.UserRepository;
import org.revature.project.miniproject.service.NotificationService;
import org.revature.project.miniproject.service.TaskHistoryService;
import org.revature.project.miniproject.service.TaskService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final TaskHistoryService taskHistoryService;
    private final NotificationService notificationService;

    public TaskServiceImpl(TaskRepository taskRepository,
                           UserRepository userRepository,
                           ProjectRepository projectRepository,
                           TaskHistoryService taskHistoryService,
                           NotificationService notificationService) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
        this.taskHistoryService = taskHistoryService;
        this.notificationService = notificationService;
    }

    // ================= CREATE TASK =================
    @Override
    public Task createTask(String title,
                           String description,
                           Long userId,
                           Long projectId) {

        Optional<User> userOpt = userRepository.findById(userId);
        Optional<Project> projectOpt = projectRepository.findById(projectId);

        if (userOpt.isEmpty() || projectOpt.isEmpty()) return null;
        if (userOpt.get().getStatus() != UserStatus.ACTIVE) return null;
        if (projectOpt.get().getStatus() == ProjectStatus.ARCHIVED) return null;

        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setAssignedUser(userOpt.get());
        task.setProject(projectOpt.get());
        task.setStatus(TaskStatus.PENDING);

        Task savedTask = taskRepository.save(task);

        // 🔔 TASK ASSIGNED NOTIFICATION
        notificationService.createNotification(
                savedTask.getAssignedUser(),
                "Task assigned: " + savedTask.getTitle(),
                NotificationType.TASK_ASSIGNED
        );

        return savedTask;
    }

    // ================= UPDATE TASK STATUS =================
    @Override
    public Task updateTaskStatus(Long taskId,
                                 TaskStatus newStatus,
                                 String reason) {

        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isEmpty()) return null;

        Task task = taskOpt.get();
        TaskStatus oldStatus = task.getStatus();

        if (oldStatus == TaskStatus.COMPLETED) return task;
        if (newStatus == TaskStatus.BLOCKED &&
                (reason == null || reason.isBlank())) return null;

        task.setStatus(newStatus);
        task.setBlockedReason(
                newStatus == TaskStatus.BLOCKED ? reason : null
        );

        Task updatedTask = taskRepository.save(task);

        // 🔥 HISTORY
        taskHistoryService.recordHistory(updatedTask, oldStatus, newStatus);

        // 🔔 NOTIFICATION
        notificationService.createNotification(
                task.getAssignedUser(),
                "Task status changed to " + newStatus,
                newStatus == TaskStatus.BLOCKED
                        ? NotificationType.TASK_BLOCKED
                        : NotificationType.TASK_STATUS_CHANGED
        );

        return updatedTask;
    }

    @Override
    public Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId).orElse(null);
    }
    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
