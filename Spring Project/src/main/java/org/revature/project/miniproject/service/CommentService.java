package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Comment;

import java.util.List;

public interface CommentService {

    Comment addComment(Long taskId, String text);

    List<Comment> getCommentsByTask(Long taskId);
}
