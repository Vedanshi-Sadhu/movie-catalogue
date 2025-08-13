package com.example.movie_catalogue.model;

public class TmdbMovie {
    private Long id;
    private String title;
    private String overview;
    private String posterPath;
    private String releaseDate;
    private double rating;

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

    // convenience
    public String getPosterFullPath() {
        if (posterPath == null || posterPath.isBlank()) return "";
        return "https://image.tmdb.org/t/p/w500" + posterPath;
    }
}
