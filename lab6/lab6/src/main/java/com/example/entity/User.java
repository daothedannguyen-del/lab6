package com.example.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Users") // [cite: 94]
public class User {
    @Id // [cite: 96]
    @Column(name = "Id")
    private String id; // [cite: 97]
    
    @Column(name = "Password")
    private String password; // [cite: 98]
    
    @Column(name = "Fullname")
    private String fullname; // [cite: 99]
    
    @Column(name = "Email")
    private String email; // [cite: 100]
    
    @Column(name = "Admin")
    private Boolean admin = false; // [cite: 101]

    @OneToMany(mappedBy = "user") // [cite: 102]
    private List<Favorite> favorites; // [cite: 103]

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Boolean getAdmin() { return admin; }
    public void setAdmin(Boolean admin) { this.admin = admin; }
    public List<Favorite> getFavorites() { return favorites; }
    public void setFavorites(List<Favorite> favorites) { this.favorites = favorites; }
}