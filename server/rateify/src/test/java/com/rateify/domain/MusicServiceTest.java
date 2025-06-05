package com.rateify.domain;

import com.rateify.data.MusicRepository;
import com.rateify.model.Music;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MusicServiceTest {

    @Autowired
    MusicService service;

    @MockBean
    MusicRepository repository;


    @Test
    void shouldFindAllMusic() {
        List<Music> musicList = new ArrayList<>();
        Music mockMusic = makeMusic();
        musicList.add(mockMusic);

        Mockito.when(repository.findAll()).thenReturn(musicList);

        List<Music> actual = service.findAll();

        assertEquals(musicList.size(), actual.size());
    }

    @Test
    void shouldFindMusicById() {
        List<Music> musicList = new ArrayList<>();
        Music mockMusic = makeMusic();
        musicList.add(mockMusic);

        Mockito.when(repository.findAll()).thenReturn(musicList);
        Mockito.when(repository.findById(1)).thenReturn(mockMusic);

        Music actual = service.findById(1);

        assertEquals(mockMusic, actual);
    }

    @Test
    void shouldFindMusicByTitle() {
        List<Music> musicList = new ArrayList<>();
        Music mockMusic = makeMusic();
        musicList.add(mockMusic);

        Mockito.when(repository.findAll()).thenReturn(musicList);

        List<Music> actual = service.findByTitle("No Love");

        assertEquals(musicList.get(0), actual.get(0));
    }

    @Test
    void shouldFindMusicByAlbum() {
        List<Music> musicList = new ArrayList<>();
        Music mockMusic = makeMusic();
        musicList.add(mockMusic);

        Mockito.when(repository.findAll()).thenReturn(musicList);

        List<Music> actual = service.findByAlbum("Eminem collections lol");

        assertEquals(musicList.get(0), actual.get(0));
    }

    @Test
    void shouldFindMusicByArtist() {
        List<Music> musicList = new ArrayList<>();
        Music mockMusic = makeMusic();
        musicList.add(mockMusic);

        Mockito.when(repository.findAll()).thenReturn(musicList);

        List<Music> actual = service.findByArtist("Eminem");

        assertEquals(musicList.get(0), actual.get(0));
    }

    @Test
    void findByGenre() {
        List<Music> musicList = new ArrayList<>();
        Music mockMusic = makeMusic();
        musicList.add(mockMusic);

        Mockito.when(repository.findAll()).thenReturn(musicList);

        List<Music> actual = service.findByGenre("Hip Hop");

        assertEquals(musicList.get(0), actual.get(0));
    }

    @Test
    void findByReleaseDate() {
        List<Music> musicList = new ArrayList<>();
        Music mockMusic = makeMusic();
        musicList.add(mockMusic);

        Mockito.when(repository.findAll()).thenReturn(musicList);

        List<Music> actual = service.findByReleaseDate(LocalDate.of(2012,10,15));

        assertEquals(musicList.get(0), actual.get(0));
    }

    @Test
    void shouldAddValidMusic() {
        Music music = makeMusic();
        music.setMusicId(0);
        Music mockMusic = makeMusic();

        Mockito.when(repository.add(music)).thenReturn(mockMusic);

        Result<Music> actual = service.add(music);

        assertEquals(mockMusic, actual.getPayload());
        assertEquals("Hip Hop", actual.getPayload().getGenre());
    }

    @Test
    void shouldNotAddInvalidMusicId() {
        Music music = makeMusic();
        Music mockMusic = makeMusic();

        Mockito.when(repository.add(music)).thenReturn(mockMusic);

        Result<Music> actual = service.add(music);

        assertFalse(actual.isSuccess());
        assertEquals("musicId id cannot be set for add operation", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotAddInvalidMusicReleaseDate() {
        Music music = makeMusic();
        music.setMusicId(0);
        music.setReleaseDate(null);
        Music mockMusic = makeMusic();

        Mockito.when(repository.add(music)).thenReturn(mockMusic);

        Result<Music> actual = service.add(music);

        assertFalse(actual.isSuccess());
        assertEquals("Release Date is Required", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldUpdateValidMusic() {
        Music music = makeMusic();

        Mockito.when(repository.update(music)).thenReturn(true);

        Result<Music> actual = service.update(music);

        assertTrue(actual.isSuccess());
    }

    @Test
    void shouldNotUpdateInvalidMusicId() {
        Music music = makeMusic();
        music.setMusicId(0);

        Mockito.when(repository.update(music)).thenReturn(false);

        Result<Music> actual = service.update(music);

        assertFalse(actual.isSuccess());
        assertEquals("musicId must be set for update operation", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotUpdateInvalidMusicArtist() {
        Music music = makeMusic();
        music.setArtist("");

        Mockito.when(repository.update(music)).thenReturn(false);

        Result<Music> actual = service.update(music);

        assertFalse(actual.isSuccess());
        assertEquals("Artist is required.", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotUpdateUnknownMusic() {
        Music music = makeMusic();

        Mockito.when(repository.update(music)).thenReturn(false);

        Result<Music> actual = service.update(music);

        assertFalse(actual.isSuccess());
        assertEquals("musicId: 1 does not exist!", actual.getErrorMessages().get(0));
    }

    @Test
    void deleteById() {
        Mockito.when(repository.deleteById(1)).thenReturn(true);
        boolean actual = service.deleteById(1);
        assertTrue(actual);

        Mockito.when(repository.deleteById(5)).thenReturn(false);
        actual = service.deleteById(5);
        assertFalse(actual);
    }


    Music makeMusic() {
        Music music = new Music();
        music.setMusicId(1);
        music.setTitle("No Love");
        music.setArtist("Eminem");
        music.setGenre("Hip Hop");
        music.setReleaseDate(LocalDate.of(2012,10,15));
        music.setAlbum("Eminem collections lol");


        return music;
    }
}