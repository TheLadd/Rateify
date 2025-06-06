package com.rateify.controller;

import com.rateify.domain.MusicService;
import com.rateify.domain.Result;
import com.rateify.model.Music;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = {"http://localhost:3000"})  // TODO
@RequestMapping("/api/music")
public class MusicController {

    private final MusicService service;

    public MusicController(MusicService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Music>> findALL() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{musicId}")
    public ResponseEntity<Music> findMusicById(@PathVariable int musicId) {
        Music music = service.findById(musicId);
        return music != null ? ResponseEntity.ok(music) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/spotify_uri/{spotifyUri}")
    public ResponseEntity<Music> findBySpotifyUri(@PathVariable String spotifyUri) {
        try {
            String decodedUri = URLDecoder.decode(spotifyUri, StandardCharsets.UTF_8);
            Optional<Music> result = (service.findBySpotifyUri(decodedUri));
            return result.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (Exception e) {
            System.err.println("Error fetching music by URI: " + spotifyUri);
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @PostMapping
    public ResponseEntity<Object> addMusic(@RequestBody Music music) {
        Result<Music> result = service.add(music);
        return result.isSuccess() ? new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED) : ErrorResponse.build(result);
    }

    @PutMapping("/{musicId}")
    public ResponseEntity<Object> updateMusic(@PathVariable int musicId, @RequestBody Music music) {
        if (musicId != music.getMusicId()) return new ResponseEntity<>(HttpStatus.CONFLICT);

        Result<Music> result = service.update(music);
        return result.isSuccess() ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : ErrorResponse.build(result);
    }

    @DeleteMapping("/{musicId}")
    public ResponseEntity<?> deleteById(@PathVariable int musicId) {
        return service.deleteById(musicId) ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
