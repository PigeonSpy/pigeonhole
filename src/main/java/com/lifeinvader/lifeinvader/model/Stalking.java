package com.lifeinvader.lifeinvader.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "stalking")
public class Stalking {
    
    @Id
    private long id;

    @ManyToOne
    @JoinColumn(name = "stalker_id")
    Profile stalker;

    @ManyToOne
    @JoinColumn(name = "stalkee_id")
    Profile stalkee;
}
