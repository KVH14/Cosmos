package io.github.kvh14.cosmos.client;

import io.github.kvh14.cosmos.dto.NasaApodResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;

@Component
public class NasaApodClient {
    private final RestClient restClient;
    private final String apiKey;

    public NasaApodClient(@Value("${nasa.api.url}") String apiUrl,
                          @Value("${nasa.api.key}") String apiKey) {

        this.restClient = RestClient.create(apiUrl);
        this.apiKey = apiKey;
    }

    public NasaApodResponse fetchByDate(LocalDate date) {

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("api_key", apiKey)
                        .queryParam("date", date.toString())
                        .build())
                .retrieve()
                .body(NasaApodResponse.class);

    }


}
