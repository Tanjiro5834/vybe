package com.vybe.vybe.model;

import jakarta.persistence.*;

@Entity
@Table(name = "songs")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    // @Column(nullable = false)
    // private String artist;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id", nullable = false)
    private Artist artist;

    @Column(nullable = false)
    private String audioUrl;

    @Column(nullable = false)
    private String coverUrl;

    private int duration; // seconds (optional)

    @Column(nullable = false)
    private String status; 

    @Column(nullable = false)
    private long streams = 0;


    // getters & setters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Artist getArtist() { return artist; }
    public String getAudioUrl() { return audioUrl; }
    public String getCoverUrl() { return coverUrl; }
    public int getDuration() { return duration; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setArtist(Artist artist) { this.artist = artist; }
    public void setAudioUrl(String audioUrl) { this.audioUrl = audioUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }
    public void setDuration(int duration) { this.duration = duration; }
    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}
    public long getStreams(){return streams;}
    public void setStreams(long streams){this.streams = streams;}
}
