package com.vybe.vybe.service;

import com.vybe.vybe.model.Artist;
import com.vybe.vybe.model.Song;
import com.vybe.vybe.repository.SongRepository;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Service
@Transactional
public class SongService {

    private final SongRepository songRepository;
    private final ArtistService artistService;
    private final String uploadDir = "uploads/music";

    public SongService(SongRepository songRepository, ArtistService artistService) {
        this.songRepository = songRepository;
        this.artistService = artistService;
    }

    /**
     * Upload song + save audio into Spring static directory
     */
    public Song uploadSong(String title, String coverUrl, MultipartFile file) throws IOException {

        if (file.isEmpty() || !file.getOriginalFilename().toLowerCase().endsWith(".mp3")) {
            throw new IllegalArgumentException("Only MP3 files are allowed");
        }

        Artist artist = artistService.getCurrentArtist();

        // ✅ ALWAYS resolve absolute project path
        Path musicDir = Paths.get(
                System.getProperty("user.dir"),
                "src", "main", "resources", "static", "music"
        );

        Files.createDirectories(musicDir);

        String filename = System.currentTimeMillis() + "-" + file.getOriginalFilename();
        Path target = musicDir.resolve(filename);

        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        Song song = new Song();
        song.setTitle(title);
        song.setCoverUrl(coverUrl);
        song.setAudioUrl("/music/" + filename); // 🌐 HTTP-accessible
        song.setArtist(artist);
        song.setStatus("PENDING");
        song.setStreams(0);

        return songRepository.save(song);
    }

    public Song updateSong(Long id, Song updated) {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Song not found"));

        song.setTitle(updated.getTitle());
        song.setCoverUrl(updated.getCoverUrl());

        return songRepository.save(song);
    }

    public void deleteSong(Long id) throws IOException {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Song not found"));

        // Delete physical file
        Path musicDir = Paths.get(
                System.getProperty("user.dir"),
                "src", "main", "resources", "static", "music"
        );

        Path filePath = musicDir.resolve(
                Paths.get(song.getAudioUrl()).getFileName().toString()
        );

        Files.deleteIfExists(filePath);
        songRepository.delete(song);
    }

    public List<Song> getMySongs() {
        Artist artist = artistService.getCurrentArtist();
        return songRepository.findByArtist(artist);
    }

    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    public Song updateStatus(Long id, String status) {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Song not found"));

        song.setStatus(status);
        return songRepository.save(song);
    }

}
