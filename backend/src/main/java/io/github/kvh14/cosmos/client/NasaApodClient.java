package io.github.kvh14.cosmos.client;

import io.github.kvh14.cosmos.dto.NasaApodResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.time.Duration;
import java.time.LocalDate;

@Component
public class NasaApodClient {
    private final RestClient restClient;
    private final String apiKey;
    private static final Duration CONNECT_TIMEOUT = Duration.ofSeconds(5);
    private static final Duration READ_TIMEOUT = Duration.ofSeconds(10);

    public NasaApodClient(@Value("${nasa.api.url}") String apiUrl,
                          @Value("${nasa.api.key}") String apiKey) {

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(CONNECT_TIMEOUT);
        factory.setReadTimeout(READ_TIMEOUT);
        this.restClient = RestClient.builder().baseUrl(apiUrl)
                .requestFactory(factory)
                .build();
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
