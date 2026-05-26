package com.epam.campus;

public class Movie implements Comparable<Movie>{
    private String title;
    private int releaseYear;
    private double  rating;
    public Movie(String title, int releaseYear, double rating) {
        setTitle(title);
        setReleaseYear(releaseYear);
        setRating(rating);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null||title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        if (releaseYear > 2026){
            throw new IllegalArgumentException("Release year cannot be greater than 2026");
        }
        this.releaseYear = releaseYear;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if (rating > 10||rating < 0){
            throw new IllegalArgumentException("Rating cannot be greater than 10");
        }
        this.rating = rating;
    }
    @Override
    public String toString() {
        return "Movie{" +
                "title='" + title + '\'' +
                ", releaseYear=" + releaseYear +
                ", rating=" + rating +
                '}';
    }
    @Override
    public int compareTo(Movie o) {
        return (int)(this.getRating()-o.getRating());
    }
}
