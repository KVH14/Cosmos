package io.github.kvh14.cosmos.dto;

import java.time.LocalDate;

public record ApodResponse(
        String title,
        LocalDate date,
        String explanation,
        String url,
        String hdUrl,
        String copyright,
        String mediaType){

}
