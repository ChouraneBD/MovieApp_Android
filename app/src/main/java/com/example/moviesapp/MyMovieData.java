package com.example.moviesapp;

public class MyMovieData {
    private int id;
    private String movieName;
    private Integer movieImage;
    private String  movieDate;

    private String description;

    public MyMovieData(int id, String movieName, String movieDate, Integer movieImage) {
        this.id = id;
        this.movieName = movieName;
        this.movieDate = movieDate;
        this.movieImage = movieImage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getMovieImage() {
        return movieImage;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getMovieDate() {
        return movieDate;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public void setMovieDate(String movieDate) {
        this.movieDate = movieDate;
    }

    public void setMovieImage(Integer movieImage) {
        this.movieImage = movieImage;
    }
}
