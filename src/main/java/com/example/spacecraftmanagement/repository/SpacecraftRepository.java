package com.example.spacecraftmanagement.repository;

import com.example.spacecraftmanagement.entity.Spacecraft;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpacecraftRepository extends JpaRepository<Spacecraft, Long> {

    // Tìm kiếm theo name hoặc manufacturer (không phân biệt hoa thường)
    Page<Spacecraft> findByNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(
            String name, String manufacturer, Pageable pageable);
}