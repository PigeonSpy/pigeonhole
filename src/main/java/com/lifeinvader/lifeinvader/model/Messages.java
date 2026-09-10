package com.lifeinvader.lifeinvader.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.sql.Date;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "messages")
public class Messages {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message_body", nullable = false, length = 200)
    private String message;

    @Column(name = "posted_at", nullable = false)
    private Date time;

    @Column(name = "likes", nullable = false)
    private Long likes;

    @ManyToOne
    @JoinColumn(name="member_id", nullable = false)
    private Profile profile;

    public Messages(String message, Date time, Long likes, Profile profile){
        this.message = message;
        this.time = time;
        this.likes = likes;
        this.profile = profile;
    }

    public Messages(String message, Long likes, Profile profile){
        this.message = message;
        this.time = Date.valueOf(LocalDate.now());
        this.likes = likes;
        this.profile = profile;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public Long getLikes() {
        return likes;
    }

    public void setLikes(Long likes) {
        this.likes = likes;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }
}
