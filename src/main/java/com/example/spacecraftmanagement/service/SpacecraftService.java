package com.example.spacecraftmanagement.service;

import com.example.spacecraftmanagement.entity.Spacecraft;
import com.example.spacecraftmanagement.repository.SpacecraftRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SpacecraftService {

    private final SpacecraftRepository repository;

    public SpacecraftService(SpacecraftRepository repository) {
        this.repository = repository;
    }

    public Page<Spacecraft> getAllSpacecraft(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Page<Spacecraft> searchSpacecraft(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllSpacecraft(pageable);
        }
        String kw = keyword.trim();
        return repository.findByNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(kw, kw, pageable);
    }

    public Optional<Spacecraft> findById(Long id) {
        return repository.findById(id);
    }

    public Spacecraft save(Spacecraft spacecraft) {
        return repository.save(spacecraft);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}