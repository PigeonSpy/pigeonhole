package com.lifeinvader.lifeinvader.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "stalking")
public class Stalking {
    
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "stalker_id")
    Profile stalker;

    @ManyToOne
    @JoinColumn(name = "stalkee_id")
    Profile stalkee;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Profile getStalker() {
        return stalker;
    }

    public void setStalker(Profile stalker) {
        this.stalker = stalker;
    }

    public Profile getStalkee() {
        return stalkee;
    }

    public void setStalkee(Profile stalkee) {
        this.stalkee = stalkee;
    }

    
}
