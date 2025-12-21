package com.vybe.vybe.controller;

import com.vybe.vybe.model.Artist;
import com.vybe.vybe.model.User;
import com.vybe.vybe.service.ArtistService;
import com.vybe.vybe.service.AuthService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/artists")
@CrossOrigin
public class ArtistController {

    private final ArtistService artistService;
    private final AuthService authService;

    public ArtistController(ArtistService artistService,
                            AuthService authService) {
        this.artistService = artistService;
        this.authService = authService;
    }

    @PostMapping("/me")
    public Artist createMyArtistProfile(@RequestBody Artist artist) {
        return artistService.createArtistProfile(artist);
    }


    // 2️⃣ Get current artist profile
    @GetMapping("/me")
    public Artist getMyArtistProfile() {
        return artistService.getCurrentArtist();
    }
}
