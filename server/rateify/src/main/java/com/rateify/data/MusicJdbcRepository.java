package com.rateify.data;

import com.rateify.data.mappers.MusicMapper;
import com.rateify.data.mappers.ReviewMapper;
import com.rateify.model.Music;
import com.rateify.model.Review;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;

@Repository
public class MusicJdbcRepository implements MusicRepository{

    private final JdbcTemplate jdbcTemplate;

    public MusicJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public List<Music> findAll() {
        final String sql = "select music_id, title, album, artist, genre, released, spotify_uri " +
                "from music limit 1000;";

        return jdbcTemplate.query(sql, new MusicMapper());
    }

    @Override
    public Music findById(int musicId) {
        final String sql = "select music_id, title, album, artist, genre, released, spotify_uri " +
                "from music where music_id = ?;";

        return jdbcTemplate.query(sql, new MusicMapper(), musicId).stream()
                .findFirst().orElse(null);
    }

    //TODO: will clean up later after testing
//    @Override
//    public List<Music> findByTitle(String title) {
//        final String sql = "select music_id, title, album, artist, genre, released, spotify_uri " +
//                "from music where title = ?;";
//
//        return jdbcTemplate.query(sql, new MusicMapper(), title);
//    }
//
//    @Override
//    public List<Music> findByArtist(String artist) {
//        final String sql = "select music_id, title, album, artist, genre, released, spotify_uri " +
//                "from music where artist = ?;";
//
//        return jdbcTemplate.query(sql, new MusicMapper(), artist);
//    }
//
//    @Override
//    public List<Music> findByAlbum(String album) {
//        final String sql = "select music_id, title, album, artist, genre, released, spotify_uri " +
//                "from music where album = ?;";
//
//        return jdbcTemplate.query(sql, new MusicMapper(), album);
//    }
//
//    @Override
//    public List<Music> findByGenre(String genre) {
//        final String sql = "select music_id, title, album, artist, genre, released, spotify_uri " +
//                "from music where genre = ?;";
//
//        return jdbcTemplate.query(sql, new MusicMapper(), genre);
//    }
//
//    @Override
//    public List<Music> findByReleaseDate(LocalDate date) {
//        final String sql = "select music_id, title, album, artist, genre, released, spotify_uri " +
//                "from music where released = date(?);";
//
//        return jdbcTemplate.query(sql, new MusicMapper(), date);
//    }

    @Override
    public Music add(Music music) {
        final String sql = "insert into music (title, artist, album, genre, released, spotify_uri) " +
                "values (?,?,?,?,?,?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, music.getTitle());
            ps.setString(2, music.getArtist());
            ps.setString(3, music.getAlbum());
            ps.setString(4, music.getGenre());
            ps.setDate(5, Date.valueOf(music.getReleaseDate()));
            ps.setString(6, music.getSpotifyUri());
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) return null;

        music.setMusicId(keyHolder.getKey().intValue());
        return music;
    }

    @Override
    public boolean update(Music music) {
        final String sql = "update music set " +
                "genre = ?, " +
                "album = ?, " +
                "artist = ?, " +
                "title = ?, " +
                "released = ?, " +
                "spotify_uri = ? " +
                "where music_id = ?;";

        //TODO: more update fields?

        return jdbcTemplate.update(sql,
                music.getGenre(),
                music.getAlbum(),
                music.getArtist(),
                music.getTitle(),
                Date.valueOf(music.getReleaseDate()),
                music.getSpotifyUri(), music.getMusicId()) > 0;
    }

    @Override
    public boolean deleteById(int musicId) {
        //delete references before deleting music record
        // review reference in audit
        jdbcTemplate.update("delete a from audit a\n" +
                "inner join review r on r.review_id = r.review_id\n" +
                "inner join music m on r.music_id = m.music_id\n" +
                "where m.music_id = ?;", musicId);

        //review reference in like
        jdbcTemplate.update("delete l from `like` l\n" +
                "inner join review r on r.review_id = l.review_id\n" +
                "inner join music m on r.music_id = m.music_id\n" +
                "where m.music_id = ?;", musicId);

        //review reference in review_tag
        jdbcTemplate.update("delete rg from review_tag rg\n" +
                "inner join review r on r.review_id = rg.review_id\n" +
                "inner join music m on r.music_id = m.music_id\n" +
                "where m.music_id = ?;", musicId);

        //delete review reference
        jdbcTemplate.update("delete r from review r\n" +
                "inner join music m on r.music_id = m.music_id\n" +
                "where m.music_id = ?;", musicId);

        //delete music
        return jdbcTemplate.update("delete from music where music_id = ?", musicId) > 0;
    }
}
