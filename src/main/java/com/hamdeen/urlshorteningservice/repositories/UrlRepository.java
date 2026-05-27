package com.hamdeen.urlshorteningservice.repositories;

import com.hamdeen.urlshorteningservice.entities.Url;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlRepository extends JpaRepository<Url, Long> {
    boolean existsByShortCode(String shortCode);
}
