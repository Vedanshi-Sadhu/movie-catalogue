package com.example.movie_catalogue.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "favorites")
public class FavoriteMovie {
    @Id
    private Long id; // use TMDb id as PK

    private String title;
    @Column(length = 2000)
    private String overview;
    private String posterPath;
    private String releaseDate;
    private double rating;

    public FavoriteMovie() {}

    public FavoriteMovie(Long id, String title, String overview, String posterPath, String releaseDate, double rating) {
        this.id = id;
        this.title = title;
        this.overview = overview;
        this.posterPath = posterPath;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getOverview() { return overview; }
    public void setOverview(String overview) { this.overview = overview; }
    public String getPosterPath() { return posterPath; }
    public void setPosterPath(String posterPath) { this.posterPath = posterPath; }
    public String getReleaseDate() { return releaseDate; }
    public void setReleaseDate(String releaseDate) { this.releaseDate = releaseDate; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public String getPosterFullPath() {
        if (posterPath == null || posterPath.isBlank()) return "";
        return "https://image.tmdb.org/t/p/w500" + posterPath;
    }
}
