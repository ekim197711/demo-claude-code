package dk.mike.democlaudecode.planet;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class PlanetServiceTest {

    @Autowired
    private PlanetService planetService;

    @Test
    void printAllPlanets() {
        List<PlanetDto> planets = planetService.getAll();

        planets.forEach(p -> System.out.printf(
            "%-20s | %-15s | %-12s | %,d%n",
            p.name(), p.galaxy(), p.climate(), p.population()
        ));
    }
}
