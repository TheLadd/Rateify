package com.rateify.data.mappers;

import com.rateify.model.Music;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class MusicMapper implements RowMapper<Music> {
    @Override
    public Music mapRow(ResultSet rs, int rowNum) throws SQLException {
        Music music = new Music();
        music.setMusicId(rs.getInt("music_id"));
        music.setTitle(rs.getString("title"));
        music.setAlbum(rs.getString("album"));
        music.setArtist(rs.getString("artist"));
        music.setGenre(rs.getString("genre"));
        music.setReleaseDate(rs.getDate("released").toLocalDate());
        music.setSpotifyUri(rs.getString("spotify_uri"));
        return music;
    }
}
