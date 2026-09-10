package com.lifeinvader.lifeinvader.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "friends")
public class Friends {
    
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private long id;

    // Profile of the friend
    @ManyToOne
    @JoinColumn(name = "friend_id")
    Profile friend;

    // Owner of the friend's list (who this person is a friend of)
    @ManyToOne
    @JoinColumn(name = "friend_of_id")
    Profile friend_of;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Profile getFriend() {
        return friend;
    }

    public void setFriend(Profile friend) {
        this.friend = friend;
    }

    public Profile getFriend_of() {
        return friend_of;
    }

    public void setFriend_of(Profile friend_of) {
        this.friend_of = friend_of;
    }

    
}
