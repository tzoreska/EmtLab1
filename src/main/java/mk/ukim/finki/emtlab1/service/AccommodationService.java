package mk.ukim.finki.emtlab1.service;

import mk.ukim.finki.emtlab1.model.Accommodation;

import java.util.List;
import java.util.Optional;

public interface AccommodationService {

    List<Accommodation> findAll();

    Optional<Accommodation> findById(Long id);

    Accommodation save(Accommodation accommodation);

    Accommodation update(Long id, Accommodation accommodation);

    void delete(Long id);

}