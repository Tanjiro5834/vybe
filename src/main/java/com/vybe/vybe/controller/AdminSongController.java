package com.vybe.vybe.controller;

import com.vybe.vybe.model.Song;
import com.vybe.vybe.service.SongService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/songs")
@CrossOrigin
public class AdminSongController {

    private final SongService songService;

    public AdminSongController(SongService songService) {
        this.songService = songService;
    }

    @PostMapping("/{id}/approve")
    public Song approveSong(@PathVariable Long id) {
        return songService.updateStatus(id, "LIVE");
    }

    @PostMapping("/{id}/reject")
    public Song rejectSong(@PathVariable Long id) {
        return songService.updateStatus(id, "REJECTED");
    }
}
