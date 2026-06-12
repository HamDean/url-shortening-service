package com.hamdeen.urlshorteningservice.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UrlDto {
    private Long id;
    private String url;
    private String shortCode;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private Integer accessCount;
}
