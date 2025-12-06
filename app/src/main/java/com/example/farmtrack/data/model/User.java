package com.example.farmtrack.data.model;

public class User {
    private int idUser;
    private String nomUser;
    private String email;
    private String motDePasse;
    private String dateNaissance;
    private String sexe;
    private String photo;

    public User() {}

    public User(int idUser, String nomUser, String email, String motDePasse, String dateNaissance, String sexe, String photo) {
        this.idUser = idUser;
        this.nomUser = nomUser;
        this.email = email;
        this.motDePasse = motDePasse;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.photo = photo;
    }

    // ----------- GETTERS -----------
    public int getIdUser() {
        return idUser;
    }

    public String getNomUser() {
        return nomUser;
    }

    public String getEmail() {
        return email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public String getDateNaissance() {
        return dateNaissance;
    }

    public String getSexe() {
        return sexe;
    }

    public String getPhoto() {
        return photo;
    }

    // ----------- SETTERS -----------
    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public void setNomUser(String nomUser) {
        this.nomUser = nomUser;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public void setDateNaissance(String dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
}
