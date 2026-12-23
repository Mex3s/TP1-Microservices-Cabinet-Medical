package ma.fsr.tp1.repository;

import ma.fsr.tp1.domain.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedecinRepository extends JpaRepository<Medecin, Long> {  }
