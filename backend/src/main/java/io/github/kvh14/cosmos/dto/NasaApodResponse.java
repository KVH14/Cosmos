package io.github.kvh14.cosmos.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record NasaApodResponse(
        String title,
        String date,
        String explanation,
        String url,
        @JsonProperty("hdurl") String hdUrl ,
        String copyright,
        @JsonProperty("media_type") String mediaType ){

}
