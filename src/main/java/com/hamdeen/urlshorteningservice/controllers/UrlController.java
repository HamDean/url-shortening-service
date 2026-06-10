package com.hamdeen.urlshorteningservice.controllers;

import com.hamdeen.urlshorteningservice.dtos.ShortenUrlRequest;
import com.hamdeen.urlshorteningservice.dtos.UrlDto;
import com.hamdeen.urlshorteningservice.services.UrlService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@AllArgsConstructor
@RequestMapping("/shorten")
public class UrlController {
    private final UrlService urlService;

    @PostMapping
    public ResponseEntity<UrlDto> shortenUrl(
            @RequestBody ShortenUrlRequest request,
            UriComponentsBuilder uriComponentsBuilder
    ) {
        var urlDto = urlService.shortenUrl(request.getUrl());
        var uri = uriComponentsBuilder.path(urlDto.getUrl()).build().toUri();
        return ResponseEntity.created(uri).body(urlDto);
    }

    // TODO: GET /shorten/{shortCode}
    @GetMapping("/{shortCode}")
    public UrlDto getUrl(@PathVariable String shortCode) {
        return urlService.originalUrl(shortCode);
    }
}
