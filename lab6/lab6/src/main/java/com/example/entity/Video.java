package com.example.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Videos") // [cite: 108]
@NamedQueries({
    @NamedQuery(name = "Video.findByKeyword", 
                query = "SELECT DISTINCT o.video FROM Favorite o WHERE o.video.title LIKE :keyword"), // Bài 3.1 [cite: 266, 267, 268]
    @NamedQuery(name = "Video.findByUser", 
                query = "SELECT o.video FROM Favorite o WHERE o.user.id = :id"), // Bài 3.2 [cite: 269, 270, 271]
    @NamedQuery(name = "Video.findInRange", 
                query = "SELECT DISTINCT o.video FROM Favorite o WHERE o.likeDate BETWEEN :min AND :max"), // Bài 3.3 [cite: 272, 273, 274]
    @NamedQuery(name = "Video.findInMonths", 
                query = "SELECT DISTINCT o.video FROM Favorite o WHERE month(o.likeDate) IN (:months)") // Bài 3.4 [cite: 275, 277, 280]
})
@NamedNativeQueries({
    @NamedNativeQuery(name = "Report.random10", 
                      query = "SELECT TOP 10 * FROM Videos ORDER BY newid()", 
                      resultClass = Video.class) // Bài 4.1 [cite: 307, 308]
})
public class Video {
    @Id // [cite: 111]
    @Column(name = "Id")
    private String id; // [cite: 112]
    
    @Column(name = "Title")
    private String title; // [cite: 113]
    
    @Column(name = "Poster")
    private String poster; // [cite: 114]
    
    @Column(name = "Description", columnDefinition = "nvarchar(MAX)")
    private String description; // [cite: 115]
    
    @Column(name = "Views")
    private Integer views = 0; // [cite: 116]
    
    @Column(name = "Active")
    private Boolean active = true; // [cite: 117]

    @OneToMany(mappedBy = "video") // [cite: 118]
    private List<Favorite> favorites; // [cite: 119]

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getViews() { return views; }
    public void setViews(Integer views) { this.views = views; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public List<Favorite> getFavorites() { return favorites; }
    public void setFavorites(List<Favorite> favorites) { this.favorites = favorites; }
}