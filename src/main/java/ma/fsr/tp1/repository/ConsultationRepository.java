package ma.fsr.tp1.repository;

import ma.fsr.tp1.domain.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> { boolean existsByRendezVousId(Long id); }
