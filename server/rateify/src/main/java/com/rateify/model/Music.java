package com.rateify.model;

import com.rateify.domain.ErrorMessageUtil;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class Music {

    private int musicId;

    @Size(max = 255, message = ErrorMessageUtil.titleTooLong)
    private String title;

    @NotBlank(message = ErrorMessageUtil.artistRequired)
    @Size(max = 255, message = ErrorMessageUtil.artistTooLong)
    private String artist;

    @Size(max = 255, message = ErrorMessageUtil.albumTooLong)
    private String album;

    @Size(max = 255, message = ErrorMessageUtil.genreTooLong)
    private String genre;

    @NotNull(message = ErrorMessageUtil.releaseDateRequired)
    private LocalDate releaseDate;

    @Size(max = 255, message = ErrorMessageUtil.spotifyUriTooLong)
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
