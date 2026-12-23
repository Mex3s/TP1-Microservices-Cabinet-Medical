package ma.fsr.tp1.repository;

import ma.fsr.tp1.domain.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {  }
