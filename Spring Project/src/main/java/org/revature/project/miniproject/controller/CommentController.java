package org.revature.project.miniproject.controller;

import org.revature.project.miniproject.entity.Comment;
import org.revature.project.miniproject.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    // 🔹 ADD COMMENT TO TASK
    @PostMapping
    public Comment addComment(@RequestParam Long taskId,
                              @RequestParam String text) {
        return commentService.addComment(taskId, text);
    }

    // 🔹 GET COMMENTS BY TASK
    @GetMapping("/task/{taskId}")
    public List<Comment> getCommentsByTask(@PathVariable Long taskId) {
        return commentService.getCommentsByTask(taskId);
    }
}
