package com.example.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Favorites", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"VideoId", "UserId"}) // Đảm bảo mỗi user chỉ thích 1 video 1 lần [cite: 64, 125, 128]
})
public class Favorite {
    @Id // [cite: 129]
    @GeneratedValue(strategy = GenerationType.IDENTITY) // [cite: 129]
    @Column(name = "Id")
    private Long id; // [cite: 129]

    @ManyToOne // [cite: 130]
    @JoinColumn(name = "UserId") // [cite: 130]
    private User user; // [cite: 131]

    @ManyToOne // [cite: 132]
    @JoinColumn(name = "VideoId") // [cite: 132]
    private Video video; // [cite: 133]

    @Column(name = "LikeDate")
    @Temporal(TemporalType.DATE) // [cite: 134]
    private Date likeDate = new Date(); // [cite: 135]

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Video getVideo() { return video; }
    public void setVideo(Video video) { this.video = video; }
    public Date getLikeDate() { return likeDate; }
    public void setLikeDate(Date likeDate) { this.likeDate = likeDate; }
}   