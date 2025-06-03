package com.rateify.data;

import com.rateify.model.Music;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class MusicJdbcRepositoryTest {

    @Autowired
    MusicRepository repository;
    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setup() {
        knownGoodState.set();
    }

    @Test
    void shouldFindAll() {
        List<Music> musicList = repository.findAll();

        assertNotNull(musicList);
        assertTrue(musicList.size() >= 2 && musicList.size() <= 5);
    }

    @Test
    void shouldFindMusicById() {
        Music music = repository.findById(2);

        assertNotNull(music);
        assertEquals("Hip Hop", music.getGenre());
        assertEquals("Eminem", music.getArtist());
        assertEquals("", music.getAlbum());
    }

    @Test
    void shouldAddMusic() {
        Music music = new Music();
        music.setGenre("classic");
        music.setArtist("Mozzart");
        music.setTitle("Mozzart classics");
        music.setReleaseDate(LocalDate.of(1980,10,10));

        music = repository.add(music);

        assertEquals("classic", music.getGenre());
    }

    @Test
    void shouldUpdateMusic() {
        Music music = repository.findById(2);
        assertNotNull(music);

        music.setAlbum("Eminem collection");
        assertTrue(repository.update(music));
    }

    @Test
    void shouldDeleteMusicById() {
        Music music = new Music();
        music.setGenre("classic");
        music.setArtist("Mozzart");
        music.setTitle("Mozzart classics");
        music.setReleaseDate(LocalDate.of(1988,04,25));

        music = repository.add(music);
        assertNotNull(music);

        assertTrue(repository.deleteById(music.getMusicId()));
        assertFalse(repository.deleteById(music.getMusicId()));
    }
}