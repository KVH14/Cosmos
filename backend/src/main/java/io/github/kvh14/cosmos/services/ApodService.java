package io.github.kvh14.cosmos.services;

import io.github.kvh14.cosmos.dto.ApodResponse;

import java.time.LocalDate;

public interface ApodService {

    ApodResponse getByDate(LocalDate date);


}

