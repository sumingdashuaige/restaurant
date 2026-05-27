package com.restaurant.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comment")
public class Comment {
    @Id
    @Column(name = "CommentID", length = 15)
    private String commentId;

    @Column(name = "OrderID", length = 15)
    private String orderId;

    @Column(name = "CommentContent", columnDefinition = "TEXT")
    private String commentContent;

    @Column(name = "StarRating")
    private Integer starRating;

    @Column(name = "CommentTime")
    private LocalDateTime commentTime;

    public Comment() {}

    public String getCommentId() { return commentId; }
    public void setCommentId(String commentId) { this.commentId = commentId; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getCommentContent() { return commentContent; }
    public void setCommentContent(String commentContent) { this.commentContent = commentContent; }
    public Integer getStarRating() { return starRating; }
    public void setStarRating(Integer starRating) { this.starRating = starRating; }
    public LocalDateTime getCommentTime() { return commentTime; }
    public void setCommentTime(LocalDateTime commentTime) { this.commentTime = commentTime; }
}
