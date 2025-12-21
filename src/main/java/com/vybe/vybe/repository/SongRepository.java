package com.vybe.vybe.repository;

import com.vybe.vybe.model.Artist;
import com.vybe.vybe.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface SongRepository extends JpaRepository<Song, Long> {
    List<Song> findByArtist(Artist artist);
}
