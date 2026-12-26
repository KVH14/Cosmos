package io.github.kvh14.cosmos.mapper;

import io.github.kvh14.cosmos.dto.ApodResponse;
import io.github.kvh14.cosmos.dto.NasaApodResponse;
import io.github.kvh14.cosmos.entity.ApodEntry;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ApodMapper {

    public ApodEntry toEntity(NasaApodResponse nasaResponse) {
        ApodEntry apodEntry = new ApodEntry();
        apodEntry.setTitle(nasaResponse.title());
        apodEntry.setDate(LocalDate.parse(nasaResponse.date()));
        apodEntry.setExplanation(nasaResponse.explanation());
        apodEntry.setUrl(nasaResponse.url());
        apodEntry.setHdUrl(nasaResponse.hdUrl());
        apodEntry.setCopyright(nasaResponse.copyright());
        apodEntry.setMediaType(nasaResponse.mediaType());
        return apodEntry;

    }

    public ApodResponse  toResponse(ApodEntry apodEntry){
        return new ApodResponse(
                apodEntry.getTitle(),
                apodEntry.getDate(),
                apodEntry.getExplanation(),
                apodEntry.getUrl(),
                apodEntry.getHdUrl(),
                apodEntry.getCopyright(),
                apodEntry.getMediaType()
        );
    }

}
