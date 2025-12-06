package com.example.farmtrack.data.model;

public class Animal {

    private int id;
    private String name;
    private String species;
    private String status;
    private String dateAdded;

    public Animal() {}

    public Animal(int id, String name, String species, String status, String dateAdded) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.status = status;
        this.dateAdded = dateAdded;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDateAdded() { return dateAdded; }
    public void setDateAdded(String dateAdded) { this.dateAdded = dateAdded; }
}

