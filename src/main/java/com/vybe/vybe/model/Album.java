package com.vybe.vybe.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "albums")
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // INTERNAL VYBE ALBUM ID

    // 🔗 Album owner
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id", nullable = false)
    private Artist artist;

    // 📀 Album metadata
    @Column(nullable = false)
    private String title;

    @Column(length = 300)
    private String description;

    @Column(nullable = false)
    private String albumType; 
    // SINGLE, EP, ALBUM (string for flexibility)

    @Column(nullable = false)
    private String coverImageUrl;

    private LocalDate releaseDate;

    // 📊 Metrics
    private long totalStreams = 0;

    // 🛡 Moderation state
    @Column(nullable = false)
    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // 🎵 Songs inside album
    // @OneToMany(mappedBy = "album", cascade = CascadeType.ALL, orphanRemoval = true)
    // @OrderBy("trackNumber ASC")
    // private List<Song> songs;

    // --- LIFECYCLE HOOKS ---
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();

        if (this.status == null) {
            this.status = "DRAFT";
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // --- GETTERS & SETTERS ---
    public Long getId() {
        return id;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAlbumType() {
        return albumType;
    }

    public void setAlbumType(String albumType) {
        this.albumType = albumType;
    }

    public String getCoverImageUrl() {
        return coverImageUrl;
    }

    public void setCoverImageUrl(String coverImageUrl) {
        this.coverImageUrl = coverImageUrl;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public long getTotalStreams() {
        return totalStreams;
    }

    public void setTotalStreams(long totalStreams) {
        this.totalStreams = totalStreams;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
