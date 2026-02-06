package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Comment;
import org.revature.project.miniproject.entity.Task;
import org.revature.project.miniproject.repository.CommentRepository;
import org.revature.project.miniproject.repository.TaskRepository;
import org.revature.project.miniproject.service.CommentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;

    public CommentServiceImpl(CommentRepository commentRepository,
                              TaskRepository taskRepository) {
        this.commentRepository = commentRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    public Comment addComment(Long taskId, String text) {

        if (text == null || text.trim().isEmpty()) {
            return null;
        }

        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isEmpty()) {
            return null;
        }

        Comment comment = new Comment();
        comment.setText(text.trim());
        comment.setTask(taskOpt.get());
        comment.setCreatedAt(LocalDateTime.now());

        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getCommentsByTask(Long taskId) {
        return commentRepository.findByTaskId(taskId);
    }
}
