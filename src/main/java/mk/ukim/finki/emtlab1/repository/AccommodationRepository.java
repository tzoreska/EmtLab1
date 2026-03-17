package mk.ukim.finki.emtlab1.repository;

import mk.ukim.finki.emtlab1.model.Accommodation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccommodationRepository extends JpaRepository<Accommodation, Long> {
}