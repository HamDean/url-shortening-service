package com.hamdeen.urlshorteningservice.services;

import com.hamdeen.urlshorteningservice.dtos.UrlDto;
import com.hamdeen.urlshorteningservice.entities.Url;
import com.hamdeen.urlshorteningservice.exceptions.ShortCodeNotFoundException;
import com.hamdeen.urlshorteningservice.mappers.UrlMapper;
import com.hamdeen.urlshorteningservice.repositories.UrlRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@AllArgsConstructor
public class UrlService {
    private final UrlRepository urlRepository;
    private final UrlMapper urlMapper;

    public UrlDto shortenUrl(String longUrl) {
        var existingurl = urlRepository.findByUrl(longUrl).orElse(null);
        if (existingurl != null) {
            return urlMapper.toUrlDto(existingurl);
        }

        var shortCode = "";
        do {
            shortCode = generateShortUrl(longUrl);
        } while (urlRepository.existsByShortCode(shortCode));

        var url = new Url();
        url.setUrl(longUrl);
        url.setShortCode(shortCode);
        url.setCreatedAt(LocalDate.now());
        url.setUpdatedAt(LocalDate.now());

        urlRepository.save(url);

        return urlMapper.toUrlDto(url);
    }

    public String generateShortUrl(String longUrl) {
        final var chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

        StringBuilder shortCode = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            shortCode.append(chars.charAt((int) (Math.random() * chars.length())));
        }

        return shortCode.toString();
    }

    public UrlDto originalUrl(String shortCode) {
        var longUrl = urlRepository.findByShortCode(shortCode).orElse(null);
        if (longUrl == null) {
            throw new ShortCodeNotFoundException();
        }
        longUrl.setAccessCount(longUrl.getAccessCount() + 1);
        urlRepository.save(longUrl);

        return urlMapper.toUrlDto(longUrl);
    }

    public void deleteOriginalUrl(String shortCode) {
        var longUrl = urlRepository.findByShortCode(shortCode).orElse(null);
        if (longUrl == null) {
            throw new ShortCodeNotFoundException();
        }

        urlRepository.delete(longUrl);
    }

    public UrlDto updateUrl(String shortCode, String longUrl) {
        var url = urlRepository.findByShortCode(shortCode).orElse(null);
        if (url == null) {
            throw new ShortCodeNotFoundException();
        }

        url.setUrl(longUrl);
        url.setUpdatedAt(LocalDate.now());

        urlRepository.save(url);

        return urlMapper.toUrlDto(url);
    }
}
