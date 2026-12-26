package io.github.kvh14.cosmos.repository;

import io.github.kvh14.cosmos.entity.ApodEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface ApodEntryRepository extends JpaRepository<ApodEntry,Long> {
    Optional<ApodEntry> findByDate(LocalDate date);


}
