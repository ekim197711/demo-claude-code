package dk.mike.democlaudecode.alien;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlienService {

    private final AlienRepository alienRepository;

    @PostConstruct
    public void loadData() {
        if (alienRepository.count() > 0) return;

        String[] names = {
            "Zorgax", "Vrelith", "Krynn", "Thalox", "Nexari",
            "Blurp", "Grixxon", "Solveth", "Plyxar", "Dumthor",
            "Rennix", "Quavex", "Molthar", "Fezzik", "Yontrix",
            "Caldrix", "Shriven", "Uvath", "Jornak", "Welphin",
            "Draxol", "Pruvis", "Stengar", "Horlak", "Bivex",
            "Trellox", "Snarvak", "Luxphar", "Grentok", "Ixidor",
            "Skarveth", "Plonkus", "Brellix", "Zymthar", "Noxiphar",
            "Virellak", "Crushnak", "Dolvex", "Omirak", "Spelthor",
            "Graxel", "Vortika", "Nemblix", "Thrallox", "Quizzix",
            "Skelvor", "Borthan", "Kelvrix", "Dromnak", "Ylveth",
            "Pazlor", "Frothix", "Ulvarak", "Snelgax", "Bremthor",
            "Zolvix", "Klarnex", "Morthlax", "Divarak", "Phethor",
            "Grumbix", "Stelvax", "Oxinark", "Drumalix", "Zynveth",
            "Craxpor", "Lurban", "Velshnak", "Frodlix", "Glipnar",
            "Thraxis", "Norplex", "Skellak", "Blentix", "Vromthar",
            "Hexolar", "Plutnark", "Gremlax", "Snirvak", "Kaldrix",
            "Brundex", "Xolveth", "Piranak", "Folthar", "Wrennix",
            "Drakpor", "Snuxar", "Glarvix", "Turblak", "Orveth",
            "Ziltrix", "Pronnax", "Shralok", "Mendlix", "Flarvik",
            "Krixnar", "Vetholk", "Braxpor", "Narlux", "Drevix"
        };

        String[] origins = {
            "Zorblax Prime", "Nebula IX", "Planet Kryth", "Vega Station", "Dark Void",
            "Andromeda Belt", "Skull Nebula", "Ion Cluster", "Rogue Moon", "Crimson Dwarf",
            "Solaris Minor", "Gamma Ridge", "Black Hole Edge", "Titan Falls", "Dust Ring"
        };

        String[] colors = {
            "Green", "Purple", "Blue", "Red", "Orange",
            "Silver", "Gold", "Black", "White", "Teal",
            "Magenta", "Yellow", "Crimson", "Violet", "Cyan"
        };

        List<Alien> aliens = new java.util.ArrayList<>();
        for (int i = 0; i < 100; i++) {
            aliens.add(Alien.builder()
                .name(names[i])
                .origin(origins[i % origins.length])
                .powerLevel(100 + (i * 97) % 9901)
                .color(colors[i % colors.length])
                .build());
        }

        alienRepository.saveAll(aliens);
    }

    public List<Alien> getAll() {
        return alienRepository.findAll();
    }

    public Alien getById(Long id) {
        return alienRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Alien not found: " + id));
    }
}
