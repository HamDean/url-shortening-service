package com.hamdeen.urlshorteningservice.mappers;

import com.hamdeen.urlshorteningservice.dtos.UrlDto;
import com.hamdeen.urlshorteningservice.entities.Url;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UrlMapper {
    UrlDto toUrlDto(Url url);
}
