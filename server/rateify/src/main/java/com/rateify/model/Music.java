package com.rateify.model;

import com.fasterxml.jackson.annotation.JsonFormat;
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
    @JsonFormat(pattern = "yyyy-MM-dd")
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Music music)) return false;

        if (getMusicId() != music.getMusicId()) return false;
        if (getTitle() != null ? !getTitle().equals(music.getTitle()) : music.getTitle() != null) return false;
        if (getArtist() != null ? !getArtist().equals(music.getArtist()) : music.getArtist() != null) return false;
        if (getAlbum() != null ? !getAlbum().equals(music.getAlbum()) : music.getAlbum() != null) return false;
        if (getGenre() != null ? !getGenre().equals(music.getGenre()) : music.getGenre() != null) return false;
        if (getReleaseDate() != null ? !getReleaseDate().equals(music.getReleaseDate()) : music.getReleaseDate() != null)
            return false;
        return getSpotifyUri() != null ? getSpotifyUri().equals(music.getSpotifyUri()) : music.getSpotifyUri() == null;
    }

    @Override
    public int hashCode() {
        int result = getMusicId();
        result = 31 * result + (getTitle() != null ? getTitle().hashCode() : 0);
        result = 31 * result + (getArtist() != null ? getArtist().hashCode() : 0);
        result = 31 * result + (getAlbum() != null ? getAlbum().hashCode() : 0);
        result = 31 * result + (getGenre() != null ? getGenre().hashCode() : 0);
        result = 31 * result + (getReleaseDate() != null ? getReleaseDate().hashCode() : 0);
        result = 31 * result + (getSpotifyUri() != null ? getSpotifyUri().hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "Music{" +
                "musicId=" + musicId +
                ", title='" + title + '\'' +
                ", artist='" + artist + '\'' +
                ", album='" + album + '\'' +
                ", genre='" + genre + '\'' +
                ", releaseDate=" + releaseDate +
                ", spotifyUri='" + spotifyUri + '\'' +
                '}';
    }
}
