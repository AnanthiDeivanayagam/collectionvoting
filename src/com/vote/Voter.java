package com.vote;

public class Voter {
    private int id;
    private String name;
    private boolean hasVoted;

    public Voter(int id, String name, boolean hasVoted) {
        this.id = id;
        this.name = name;
        this.hasVoted = hasVoted;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public boolean hasVoted() { return hasVoted; }

    public void setHasVoted(boolean voted) { this.hasVoted = voted; }
}