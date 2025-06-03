package com.rateify.data;

import com.rateify.model.Music;

import java.time.LocalDate;
import java.util.List;

public interface MusicRepository {

    List<Music> findAll();

    Music findById(int musicId);

    Music add(Music music);

    boolean update(Music music);

    boolean deleteById(int musicId);
}
