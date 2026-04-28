package com.example.spacecraftmanagement.config;

import com.example.spacecraftmanagement.entity.Spacecraft;
import com.example.spacecraftmanagement.repository.SpacecraftRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final SpacecraftRepository repository;

    public DataInitializer(SpacecraftRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            List<Spacecraft> list = List.of(
                    new Spacecraft(null, "Falcon 9", "SpaceX", LocalDate.of(2010, 6, 4)),
                    new Spacecraft(null, "Starship", "SpaceX", LocalDate.of(2023, 4, 20)),
                    new Spacecraft(null, "Crew Dragon", "SpaceX", LocalDate.of(2020, 5, 30)),
                    new Spacecraft(null, "Artemis I", "NASA", LocalDate.of(2022, 11, 16)),
                    new Spacecraft(null, "SLS Rocket", "NASA", LocalDate.of(2022, 11, 16)),
                    new Spacecraft(null, "New Shepard", "Blue Origin", LocalDate.of(2021, 7, 20)),
                    new Spacecraft(null, "Ariane 5", "ESA", LocalDate.of(1996, 10, 17)),
                    new Spacecraft(null, "Proton-M", "Roscosmos", LocalDate.of(2001, 1, 1)),
                    new Spacecraft(null, "Long March 5", "CNSA", LocalDate.of(2016, 11, 3)),
                    new Spacecraft(null, "H-IIB", "JAXA", LocalDate.of(2009, 9, 10))
            );
            repository.saveAll(list);
            System.out.println("Đã seeding 10 tàu vũ trụ!");
        }
    }
}