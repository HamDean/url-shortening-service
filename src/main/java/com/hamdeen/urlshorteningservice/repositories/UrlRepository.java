package com.hamdeen.urlshorteningservice.repositories;

import com.hamdeen.urlshorteningservice.entities.Url;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<Url, Long> {
    boolean existsByShortCode(String shortCode);

    Optional<Url> findByUrl(String url);

    Optional<Url> findByShortCode(String shortCode);
}
