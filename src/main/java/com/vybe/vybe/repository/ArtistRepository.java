package com.vybe.vybe.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vybe.vybe.model.Artist;
import com.vybe.vybe.model.User;

public interface ArtistRepository extends JpaRepository<Artist, Long>{
    Optional<Artist> findByUserId(Long id);
    Optional<Artist> findByUser(User user);
    boolean existsByUserId(Long userId);
}
