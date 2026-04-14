package com.slide1.Entity;

import java.util.List;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;

@Entity
@Table(name = "videos")
public class Video {
    @Id
    @Column(name = "Id")
    private String id;

    @Column(name = "Title")
    private String title;

    @Column(name = "Poster")
    private String poster;

    @Column(name = "Description")
    private String description; 

    @Column(name = "Active")
    private boolean active;

    @Column(name = "Views")
    private int views; 

    @OneToMany(mappedBy = "video")
    private List<Favorite> favorites;

    // --- CONSTRUCTORS ---
    public Video() {
    }

    public Video(String id, String title, String poster, String description, boolean active, int views) {
        this.id = id;
        this.title = title;
        this.poster = poster;
        this.description = description;
        this.active = active;
        this.views = views;
    }

    // --- GETTERS AND SETTERS (Viết tay hoàn toàn) ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public List<Favorite> getFavorites() {
        return favorites;
    }

    public void setFavorites(List<Favorite> favorites) {
        this.favorites = favorites;
    }
}