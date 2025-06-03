package com.rateify.model;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class Music {

    private int musicId;

    @Size(max = 255, message = "Title must be less than 255 characters.")
    private String title;

    @NotBlank(message = "Artist is required.")
    @Size(max = 255, message = "Artist must be less than 255 characters.")
    private String artist;

    @Size(max = 255, message = "Album must be less than 255 characters.")
    private String album;

    @Size(max = 255, message = "Genre must be less than 255 characters.")
    private String genre;

    @NotNull(message = "Release Date is required.")
    private LocalDate releaseDate;

    @Size(max = 255, message = "Spotify URI must be less than 255 characters.")
    private String spotifyUri;

    public int getMusicId() {
        return musicId;
    }

    public void setMusicId(int musicId) {
        this.musicId = musicId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getSpotifyUri() {
        return spotifyUri;
    }

    public void setSpotifyUri(String spotifyUri) {
        this.spotifyUri = spotifyUri;
    }
}
