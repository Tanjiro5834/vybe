package com.vybe.vybe.controller;
import com.vybe.vybe.model.Song;
import com.vybe.vybe.repository.SongRepository;
import com.vybe.vybe.service.SongService;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/songs")
@CrossOrigin // allow frontend calls
public class SongController {
    private final SongService songService;

    @Value("${app.music.upload-dir}")
    private String uploadDir;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    //read
    @GetMapping("/me")
    public List<Song> getMySongs(){
        return songService.getMySongs();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Song uploadSong(
            @RequestParam("title") String title,
            @RequestParam("coverUrl") String coverUrl,
            @RequestParam("file") MultipartFile file
    ) throws IOException {
        if (!file.getOriginalFilename().endsWith(".mp3")) {
            throw new RuntimeException("Only MP3 files allowed");
        }

        return songService.uploadSong(title, coverUrl, file);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Song updateSong(@PathVariable Long id, @RequestBody Song updated) {
        return songService.updateSong(id, updated);
    }

    // DELETE (DB + FILE)
    @DeleteMapping("/me/{id}")
    public void deleteSong(@PathVariable Long id) throws IOException {
        songService.deleteSong(id);
    }

    @GetMapping
    public List<Song> getAllSongs() {
        return songService.getAllSongs();
    }
}
