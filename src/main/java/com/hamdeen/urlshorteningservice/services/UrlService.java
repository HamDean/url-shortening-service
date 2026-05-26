package com.hamdeen.urlshorteningservice.services;

import com.hamdeen.urlshorteningservice.dtos.UrlDto;
import com.hamdeen.urlshorteningservice.entities.Url;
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
        // TODO - implement short code generation
        var shortCode = longUrl.substring(longUrl.lastIndexOf('/') + 1);

        var url = new Url();
        url.setUrl(longUrl);
        url.setShortCode(shortCode);
        url.setCreatedAt(LocalDate.now());
        url.setUpdatedAt(LocalDate.now());

        urlRepository.save(url);

        return urlMapper.toUrlDto(url);
    }
}
