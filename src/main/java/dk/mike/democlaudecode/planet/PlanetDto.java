package dk.mike.democlaudecode.planet;

public record PlanetDto(
    Long id,
    String name,
    String galaxy,
    String climate,
    long population
) {
    static PlanetDto from(Planet planet) {
        return new PlanetDto(
            planet.getId(),
            planet.getName(),
            planet.getGalaxy(),
            planet.getClimate(),
            planet.getPopulation()
        );
    }
}
