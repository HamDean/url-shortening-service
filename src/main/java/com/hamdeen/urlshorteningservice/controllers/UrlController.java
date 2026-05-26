package com.hamdeen.urlshorteningservice.controllers;

import com.hamdeen.urlshorteningservice.dtos.ShortenUrlRequest;
import com.hamdeen.urlshorteningservice.dtos.UrlDto;
import com.hamdeen.urlshorteningservice.services.UrlService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@AllArgsConstructor
public class UrlController {
    private final UrlService urlService;

    @PostMapping("/shorten")
    public ResponseEntity<UrlDto> shortenUrl(
            @RequestBody ShortenUrlRequest request,
            UriComponentsBuilder uriComponentsBuilder
    ) {
        var urlDto = urlService.shortenUrl(request.getUrl());
        var uri = uriComponentsBuilder.path(urlDto.getUrl()).build().toUri();
        return ResponseEntity.created(uri).body(urlDto);
    }
}
