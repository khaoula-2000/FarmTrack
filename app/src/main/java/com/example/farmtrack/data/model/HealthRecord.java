package com.example.farmtrack.data.model;

public class HealthRecord {

    private int id;
    private int animalId;
    private String title;
    private String date;
    private String details;

    // Getters
    public int getId() { return id; }
    public int getAnimalId() { return animalId; }
    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getDetails() { return details; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setAnimalId(int animalId) { this.animalId = animalId; }
    public void setTitle(String title) { this.title = title; }
    public void setDate(String date) { this.date = date; }
    public void setDetails(String details) { this.details = details; }

}
