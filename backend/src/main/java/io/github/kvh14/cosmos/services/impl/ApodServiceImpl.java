package io.github.kvh14.cosmos.services.impl;

import io.github.kvh14.cosmos.client.NasaApodClient;
import io.github.kvh14.cosmos.dto.ApodResponse;
import io.github.kvh14.cosmos.dto.NasaApodResponse;
import io.github.kvh14.cosmos.entity.ApodEntry;
import io.github.kvh14.cosmos.exception.InvalidDateException;
import io.github.kvh14.cosmos.mapper.ApodMapper;
import io.github.kvh14.cosmos.repository.ApodEntryRepository;
import io.github.kvh14.cosmos.services.ApodService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;




@Service
public class ApodServiceImpl implements ApodService {

    private static final LocalDate FIRST_APOD_DATE = LocalDate.of(1995, 6, 16);
    private final ApodEntryRepository repository;
    private final NasaApodClient nasaClient;
    private final ApodMapper mapper;

    public ApodServiceImpl(ApodEntryRepository repository, NasaApodClient nasaClient, ApodMapper mapper) {
        this.repository = repository;
        this.nasaClient = nasaClient;
        this.mapper = mapper;
    }


    @Override
    public ApodResponse getByDate(LocalDate date) {

        // Validate date range: APOD only exists from 1995-06-16 to today
        if (date.isAfter(LocalDate.now())) {
            throw new InvalidDateException("Date cannot be in the future");
        }


        if (date.isBefore(FIRST_APOD_DATE)) {
            throw new InvalidDateException("APOD starts on 1995-06-16");
        }

        // Use cached photo if available, otherwise fetch from NASA

        return repository.findByDate(date)
                .map(entry -> mapper.toResponse(entry))
                .orElseGet(() -> fetchAndSave(date));


    }

    private ApodResponse fetchAndSave(LocalDate date) {
        // Fetch from NASA, save to database and return the response
        NasaApodResponse nasaResponse = nasaClient.fetchByDate(date);
        ApodEntry entry = mapper.toEntity(nasaResponse);
        ApodEntry saved = repository.save(entry);
        return mapper.toResponse(saved);

    }


}
