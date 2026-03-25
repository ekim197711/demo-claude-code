package dk.mike.democlaudecode.alien;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/aliens")
@RequiredArgsConstructor
public class AlienController {

    private final AlienService alienService;

    @GetMapping
    public List<Alien> getAll() {
        return alienService.getAll();
    }

    @GetMapping("/{id}")
    public Alien getById(@PathVariable Long id) {
        return alienService.getById(id);
    }
}
