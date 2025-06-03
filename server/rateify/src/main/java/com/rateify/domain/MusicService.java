package com.rateify.domain;

import com.rateify.data.MusicJdbcRepository;
import com.rateify.data.MusicRepository;
import com.rateify.model.Music;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MusicService {

    private final MusicRepository musicRepository;

    public MusicService(MusicRepository musicRepository) {
        this.musicRepository = musicRepository;
    }

    public List<Music> findAll() {return musicRepository.findAll();}

    public Music findById(int musicId) {return musicRepository.findById(musicId);}

    public List<Music> findByTitle(String title) {
        return findAll().stream().filter(m -> m.getTitle().equalsIgnoreCase(title)).collect(Collectors.toList());
    }
    public List<Music> findByAlbum(String album) {
        return findAll().stream().filter(m -> m.getAlbum().equalsIgnoreCase(album)).collect(Collectors.toList());
    }
    public List<Music> findByArtist(String artist) {
        return findAll().stream().filter(m -> m.getArtist().equalsIgnoreCase(artist)).collect(Collectors.toList());
    }
    public List<Music> findByGenre(String genre) {
        return findAll().stream().filter(m -> m.getGenre().equalsIgnoreCase(genre)).collect(Collectors.toList());
    }

    public List<Music> findByReleaseDate(LocalDate date) {
        return findAll().stream().filter(m -> m.getReleaseDate().isEqual(date)).collect(Collectors.toList());
    }

    public Result<Music> add(Music music) {
        Result<Music> result = new Result<>();
        if (music.getMusicId() !=0){
            result.addMessage("musicId id cannot be set fr add operation");
            return result;
        }

        //TODO validations api

        music = musicRepository.add(music);
        result.setPayload(music);
        return result;
    }

    public Result<Music> update(Music music) {
        Result<Music> result = new Result<>();

        if (music.getMusicId() <= 0){
            result.addMessage("musicId must be set for update operation");
            return result;
        }

        //TODO: validations api

        if (!musicRepository.update(music)){
            result.addMessage(String.format("musicId: %d does not exist!",music.getMusicId()));
            return result;
        }

        return result;
    }

    public boolean deleteById(int musicId) {
        return musicRepository.deleteById(musicId);
    }
}
