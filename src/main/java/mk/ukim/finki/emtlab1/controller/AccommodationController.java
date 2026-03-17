package mk.ukim.finki.emtlab1.controller;

import mk.ukim.finki.emtlab1.model.Accommodation;
import mk.ukim.finki.emtlab1.service.AccommodationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accommodations")
public class AccommodationController {

    private final AccommodationService accommodationService;

    public AccommodationController(AccommodationService accommodationService) {
        this.accommodationService = accommodationService;
    }

    @GetMapping
    public List<Accommodation> findAll() {
        return accommodationService.findAll();
    }

    @GetMapping("/{id}")
    public Accommodation findById(@PathVariable Long id) {
        return accommodationService.findById(id).orElse(null);
    }

    @PostMapping
    public Accommodation save(@RequestBody Accommodation accommodation) {
        return accommodationService.save(accommodation);
    }

    @PutMapping("/{id}")
    public Accommodation update(@PathVariable Long id, @RequestBody Accommodation accommodation) {
        return accommodationService.update(id, accommodation);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        accommodationService.delete(id);
    }
}