package com.vybe.vybe.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "artists")
public class Artist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // INTERNAL VYBE ARTIST ID

    // 🔐 Link artist to authenticated user
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // 🎵 Public artist info
    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String primaryGenre;

    @Column(length = 300)
    private String bio;

    // 🖼 Profile image (stored path or URL)
    @Lob
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String profileImageUrl;

    // 🌐 Optional external presence
    private String instagramUsername;

    private String spotifyArtistId; // OPTIONAL, external only

    // 📊 Platform metrics (can be updated async)
    private long totalStreams = 0;

    private boolean verified = false;

    // ⏱ Metadata
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // 🔗 Relationships
    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Song> songs;

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Album> albums;

    // --- LIFECYCLE HOOKS ---
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // --- GETTERS & SETTERS ---
    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrimaryGenre() {
        return primaryGenre;
    }

    public void setPrimaryGenre(String primaryGenre) {
        this.primaryGenre = primaryGenre;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public String getInstagramUsername() {
        return instagramUsername;
    }

    public void setInstagramUsername(String instagramUsername) {
        this.instagramUsername = instagramUsername;
    }

    public String getSpotifyArtistId() {
        return spotifyArtistId;
    }

    public void setSpotifyArtistId(String spotifyArtistId) {
        this.spotifyArtistId = spotifyArtistId;
    }

    public long getTotalStreams() {
        return totalStreams;
    }

    public void setTotalStreams(long totalStreams) {
        this.totalStreams = totalStreams;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
