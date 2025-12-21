package com.vybe.vybe.service;

import com.vybe.vybe.model.User;
import com.vybe.vybe.model.Artist;
import com.vybe.vybe.repository.ArtistRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class ArtistService {
    private final ArtistRepository artistRepository;
    private final AuthService authService;

    public ArtistService(ArtistRepository artistRepository,AuthService authService){
        this.artistRepository = artistRepository;
        this.authService = authService;
    }

    private void ensureArtistDoesNotExist(User user) {
        if (artistRepository.existsByUserId(user.getId())) {
            throw new IllegalStateException("Artist profile already exists for this user.");
        }
    }

    private void validateArtistProfile(Artist artist) {
        if (artist.getName() == null || artist.getName().isBlank()) {
            throw new IllegalArgumentException("Artist name is required.");
        }

        if (artist.getPrimaryGenre() == null || artist.getPrimaryGenre().isBlank()) {
            throw new IllegalArgumentException("Primary genre is required.");
        }

        if (artist.getProfileImageUrl() == null || artist.getProfileImageUrl().isBlank()) {
            throw new IllegalArgumentException("Profile image is required.");
        }
    }

    private void setDefaultValues(Artist artist) {
        artist.setVerified(false);
        artist.setTotalStreams(0);
    }

    public Artist createArtistProfile(Artist artist) {
        User authenticatedUser = authService.getCurrentUser();

        ensureArtistDoesNotExist(authenticatedUser);

        artist.setUser(authenticatedUser);

        validateArtistProfile(artist);
        setDefaultValues(artist);

        return artistRepository.save(artist);
    }


    public Artist getArtistForUser(User authenticatedUser) {
        return artistRepository.findByUserId(authenticatedUser.getId())
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Artist profile not found"
        ));
    }

    public Artist getCurrentArtist(){
        User user = authService.getCurrentUser();
        return artistRepository.findByUser(user)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Artist profile not found"
        ));
    }
}
