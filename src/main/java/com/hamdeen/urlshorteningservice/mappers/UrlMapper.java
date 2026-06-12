package com.hamdeen.urlshorteningservice.mappers;

import com.hamdeen.urlshorteningservice.dtos.UrlDto;
import com.hamdeen.urlshorteningservice.entities.Url;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UrlMapper {
    @Mapping(target = "accessCount", source = "accessCount")
    UrlDto toUrlDto(Url url);
}
