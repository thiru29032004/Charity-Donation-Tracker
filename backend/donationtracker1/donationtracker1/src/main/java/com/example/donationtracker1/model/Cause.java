package com.example.donationtracker1.model;

import jakarta.persistence.*;

@Entity
@Table(name = "causes")
public class Cause {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ngo; // Name of NGO creating the cause
    private String title;
    private int goal;
    private int collected;
    private boolean active;

    public Cause() {}

    public Cause(Long id, String ngo, String title, int goal, int collected, boolean active) {
        this.id = id;
        this.ngo = ngo;
        this.title = title;
        this.goal = goal;
        this.collected = collected;
        this.active = active;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNgo() { return ngo; }
    public void setNgo(String ngo) { this.ngo = ngo; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getGoal() { return goal; }
    public void setGoal(int goal) { this.goal = goal; }

    public int getCollected() { return collected; }
    public void setCollected(int collected) { this.collected = collected; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
