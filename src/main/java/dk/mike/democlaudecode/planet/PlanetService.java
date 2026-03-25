package dk.mike.democlaudecode.planet;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanetService {

    private final PlanetRepository planetRepository;

    @PostConstruct
    public void loadData() {
        if (planetRepository.count() > 0) return;

        planetRepository.saveAll(List.of(
            planet("Zorblax Prime",   "Andromeda",   "Volcanic",    4_200_000_000L),
            planet("Nebula IX",        "Milky Way",   "Gaseous",     780_000_000L),
            planet("Kryth",            "Triangulum",  "Arctic",      1_100_000_000L),
            planet("Vega Station",     "Milky Way",   "Desert",      320_000_000L),
            planet("Dark Void",        "Void Expanse", "Frozen",     12_000_000L),
            planet("Andromeda Belt",   "Andromeda",   "Temperate",   9_800_000_000L),
            planet("Skull Nebula",     "Pinwheel",    "Toxic",       560_000_000L),
            planet("Ion Cluster",      "Sombrero",    "Electric",    2_400_000_000L),
            planet("Rogue Moon",       "Milky Way",   "Barren",      45_000_000L),
            planet("Crimson Dwarf",    "Triangulum",  "Scorching",   890_000_000L),
            planet("Solaris Minor",    "Milky Way",   "Tropical",    3_300_000_000L),
            planet("Gamma Ridge",      "Whirlpool",   "Stormy",      670_000_000L),
            planet("Black Hole Edge",  "Cartwheel",   "Radiation",   8_000_000L),
            planet("Titan Falls",      "Andromeda",   "Misty",       1_750_000_000L),
            planet("Dust Ring",        "Sombrero",    "Arid",        430_000_000L)
        ));
    }

    private Planet planet(String name, String galaxy, String climate, long population) {
        return Planet.builder()
            .name(name)
            .galaxy(galaxy)
            .climate(climate)
            .population(population)
            .build();
    }

    public List<PlanetDto> getAll() {
        return planetRepository.findAll().stream().map(PlanetDto::from).toList();
    }

    public PlanetDto getById(Long id) {
        return planetRepository.findById(id)
            .map(PlanetDto::from)
            .orElseThrow(() -> new IllegalArgumentException("Planet not found: " + id));
    }
}
