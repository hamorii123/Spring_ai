package com.example.demo.repository;

import com.example.demo.model.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface LocationRepository extends JpaRepository<Location, Long> {

    // Wyszukiwanie lokalizacji według kraju z paginacją
    Page<Location> findByCountry(String country, Pageable pageable);

    // Wyszukiwanie pojedynczej lokalizacji według nazwy miasta
    Location findByCity(String city);
}