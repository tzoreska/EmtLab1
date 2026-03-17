package mk.ukim.finki.emtlab1.service;

import mk.ukim.finki.emtlab1.model.Accommodation;
import mk.ukim.finki.emtlab1.repository.AccommodationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccommodationServiceImpl implements AccommodationService {

    private final AccommodationRepository accommodationRepository;

    public AccommodationServiceImpl(AccommodationRepository accommodationRepository) {
        this.accommodationRepository = accommodationRepository;
    }

    @Override
    public List<Accommodation> findAll() {
        return accommodationRepository.findAll();
    }

    @Override
    public Optional<Accommodation> findById(Long id) {
        return accommodationRepository.findById(id);
    }

    @Override
    public Accommodation save(Accommodation accommodation) {
        return accommodationRepository.save(accommodation);
    }

    @Override
    public Accommodation update(Long id, Accommodation accommodation) {
        //accommodation.setId(id);
        return accommodationRepository.save(accommodation);
    }

    @Override
    public void delete(Long id) {
        accommodationRepository.deleteById(id);
    }
}