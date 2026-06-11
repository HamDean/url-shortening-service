package com.hamdeen.urlshorteningservice.controllers;

import com.hamdeen.urlshorteningservice.dtos.ShortenUrlRequest;
import com.hamdeen.urlshorteningservice.dtos.UrlDto;
import com.hamdeen.urlshorteningservice.exceptions.ShortCodeNotFoundException;
import com.hamdeen.urlshorteningservice.services.UrlService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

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

    @GetMapping("/{shortCode}")
    public UrlDto getUrl(@PathVariable String shortCode) {
        return urlService.originalUrl(shortCode);
    }

    @DeleteMapping("/{shortCode}")
    public ResponseEntity<Void> deleteUrl(@PathVariable String shortCode) {
        urlService.deleteOriginalUrl(shortCode);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{shortCode}")
    public ResponseEntity<UrlDto> updateUrl(@PathVariable String shortCode, @RequestBody ShortenUrlRequest request) {
        var urlDto = urlService.updateUrl(shortCode, request.getUrl());

        return ResponseEntity.ok(urlDto);
    }

    @ExceptionHandler(ShortCodeNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound() {
        return new ResponseEntity<>(Map.of("error", "short Url was not found") ,HttpStatus.NOT_FOUND);
    }
}
