package com.lifeinvader.lifeinvader.model;

import java.util.Base64;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// IMPORTANT WORK SO FAR:
// need to implement FRIENDS!!!
@Entity
@Table(name = "profiles")
public class Profile {
    
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private long memberId;

    @Column(name = "username", nullable = false, length = 100)
    private String name;

    @Column(name = "email", unique = true, length = 50, nullable = false)
    @Email
    private String email;

    @OneToMany(mappedBy = "stalker")
    Set<Stalking> stalking;

    @OneToMany(mappedBy = "stalkee")
    Set<Stalking> stalkers;

    @OneToMany(mappedBy = "profile")
    private Set<Messages> messages;

    @Column(nullable = false, length = 64)
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters long.")
    private String password;

    @Column(name = "occupation", length = 50, nullable = true)
    private String occupation;

    @OneToMany(mappedBy = "friend_of")
    Set<Friends> friends;

    @OneToOne
    @JoinColumn(name = "profile_picture_id", referencedColumnName = "id")
    private Image profilePicture;
    
    public Profile() {
    }

    public Profile(String email, Set<Stalking> stalking, Set<Stalking> stalkers, Set<Messages> messages, String password){
        this.email = email;
        this.stalking = stalking;
        this.stalkers = stalkers;
        this.messages = messages;
        this.password = password;
    }

    public String getProfilePictureBase64() {
        Image img = getProfileImage();
        if (img != null && img.getContent() != null){
            return Base64.getEncoder().encodeToString(img.getContent());
        }
        return null;
    }
    
    public long getMemberId() {
        return memberId;
    }

    public void setMemberId(long memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Stalking> getStalking() {
        return stalking;
    }

    public void setStalking(Set<Stalking> stalking) {
        this.stalking = stalking;
    }

    public Set<Stalking> getStalkers() {
        return stalkers;
    }

    public void setStalkers(Set<Stalking> stalkers) {
        this.stalkers = stalkers;
    }

    public Set<Messages> getMessages() {
        return messages;
    }

    public void setMessages(Set<Messages> messages) {
        this.messages = messages;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Image getProfileImage(){
        return profilePicture;
    }

    public void setProfileImage(Image profilePicture){
        this.profilePicture = profilePicture;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public Set<Friends> getFriends() {
        return friends;
    }

    public void setFriends(Set<Friends> friends) {
        this.friends = friends;
    }

    
}
