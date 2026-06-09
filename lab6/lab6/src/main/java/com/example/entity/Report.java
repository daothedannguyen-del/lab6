package com.example.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@NamedStoredProcedureQueries({
    @NamedStoredProcedureQuery(
        name = "Report.favoriteByYear",
        procedureName = "spFavoriteByYear", // Gọi đúng Proc trong SQL Server [cite: 337, 339]
        parameters = {
            @StoredProcedureParameter(name = "Year", type = Integer.class, mode = ParameterMode.IN) // [cite: 341, 342]
        },
        resultClasses = {Report.class} // [cite: 343]
    )
})
public class Report {
    @Id
    private Serializable group; // [cite: 197, 202]
    private Long likes; // [cite: 198, 202]
    @Temporal(TemporalType.DATE)
    private Date newest; // [cite: 199, 202]
    @Temporal(TemporalType.DATE)
    private Date oldest; // [cite: 200, 202]

    public Report() {} // Constructor mặc định bắt buộc phải có

    public Report(Serializable group, Long likes, Date newest, Date oldest) { // [cite: 202]
        this.group = group; // [cite: 204]
        this.likes = likes; // [cite: 205]
        this.newest = newest; // [cite: 206]
        this.oldest = oldest; // [cite: 207]
    }

    public Serializable getGroup() { return group; }
    public void setGroup(Serializable group) { this.group = group; }
    public Long getLikes() { return likes; }
    public void setLikes(Long likes) { this.likes = likes; }
    public Date getNewest() { return newest; }
    public void setNewest(Date newest) { this.newest = newest; }
    public Date getOldest() { return oldest; }
    public void setOldest(Date oldest) { this.oldest = oldest; }
}