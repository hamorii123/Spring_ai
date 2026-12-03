package com.example.demo.repository;

import com.example.demo.model.Location;
import com.example.demo.model.Measurement;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

@RepositoryRestResource
public interface MeasurementRepository extends JpaRepository<Measurement, Long> {

    Page<Measurement> findByDateGreaterThanEqualAndLocation(
            @Param("date") LocalDateTime date,
            @Param("location") Location location,
            Pageable pageable
    );
}