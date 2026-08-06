package com.lifeinvader.lifeinvader.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "friends")
public class Friends {
    
    @Id
    private long id;

    // Profile of the friend
    @ManyToOne
    @JoinColumn(name = "friend_id")
    Profile friend;

    // Owner of the friend's list (who this person is a friend of)
    @ManyToOne
    @JoinColumn(name = "friend_of_id")
    Profile friend_of;
}
