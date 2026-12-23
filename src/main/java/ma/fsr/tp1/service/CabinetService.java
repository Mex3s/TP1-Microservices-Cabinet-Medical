package ma.fsr.tp1.service;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.domain.*;
import ma.fsr.tp1.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
@RequiredArgsConstructor
public class CabinetService {
    private final PatientRepository patients;
    private final MedecinRepository medecins;
    private final RendezVousRepository rendezVous;
    private final ConsultationRepository consultations;

    private ResponseStatusException bad(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
    public List<Patient> patients() { return patients.findAll(); }
    public List<Medecin> medecins() { return medecins.findAll(); }
    public List<RendezVous> rendezVous() { return rendezVous.findAll(); }
    public List<Consultation> consultations() { return consultations.findAll(); }

    public Patient creerPatient(Patient p) {
        if (p.getNom() == null || p.getNom().isBlank()) throw bad("Nom du patient requis");
        p.setId(null);
        return patients.save(p);
    }
    public Medecin creerMedecin(Medecin m) {
        if (m.getNom() == null || m.getNom().isBlank()) throw bad("Nom du medecin requis");
        m.setId(null);
        return medecins.save(m);
    }

    public RendezVous creerRendezVous(LocalDate date, String statut, Long patientId, Long medecinId) {
        if (date == null || statut == null || statut.isBlank() || patientId == null || medecinId == null) throw bad("Date, statut, patientId et medecinId requis");
        Patient p = patients.findById(patientId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient introuvable"));
        Medecin m = medecins.findById(medecinId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Medecin introuvable"));
        RendezVous r = new RendezVous();
        r.setDateRdv(date);
        r.setStatut(statut);
        r.setPatient(p);
        r.setMedecin(m);
        return rendezVous.save(r);
    }

    public Consultation enregistrerConsultation(LocalDate date, String rapport, Long rendezVousId) {
        if (date == null || rapport == null || rapport.isBlank() || rendezVousId == null) throw bad("Date, rapport et rendezVousId requis");
        RendezVous r = rendezVous.findById(rendezVousId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rendez-vous introuvable"));
        if (consultations.existsByRendezVousId(rendezVousId)) throw new ResponseStatusException(HttpStatus.CONFLICT, "Consultation deja enregistree");
        Consultation c = new Consultation();
        c.setDateConsultation(date);
        c.setRapport(rapport);
        c.setRendezVous(r);
        return consultations.save(c);
    }
}
