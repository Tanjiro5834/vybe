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

    public SongService(SongRepository songRepository, ArtistService artistService){
        this.songRepository = songRepository;
        this.artistService = artistService;
    }

    public Song uploadSong(String title, String coverUrl, MultipartFile file) throws IOException{
        if (file.isEmpty() || !file.getOriginalFilename().endsWith(".mp3")) {
            throw new IllegalArgumentException("Only MP3 files are allowed");
        }

        Artist artist = artistService.getCurrentArtist();

        //Save file to disk
        Files.createDirectories(Paths.get(uploadDir));

        String filename = System.currentTimeMillis() + "-" + file.getOriginalFilename();
        Path target = Paths.get(uploadDir).resolve(filename);

        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        Song song = new Song();
        song.setTitle(title);
        song.setCoverUrl(coverUrl);
        song.setAudioUrl("/music/" + filename);
        song.setArtist(artist);
        song.setStatus("PENDING");
        song.setStreams(0);

        return songRepository.save(song);
    }

    public Song updateSong(Long id, Song updated){
        Song song = songRepository.findById(id).orElseThrow(() -> new RuntimeException("Song not found"));
        song.setTitle(updated.getTitle());
        song.setCoverUrl(updated.getCoverUrl());
        return songRepository.save(song);
    }

    public void deleteSong(Long id) throws IOException{
        Song song = songRepository.findById(id).orElseThrow(() -> new RuntimeException("Song not found"));
        Path filePath = Paths.get(uploadDir)
         .resolve(Paths.get(song.getAudioUrl()).getFileName().toString());
         Files.deleteIfExists(filePath);
         songRepository.delete(song);
    }

    public List<Song> getMySongs(){
        Artist artist = artistService.getCurrentArtist();
        return songRepository.findByArtist(artist);
    }
}
