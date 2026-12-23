package ma.fsr.tp1.web;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import ma.fsr.tp1.domain.*;
import ma.fsr.tp1.service.CabinetService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CabinetController {
    private final CabinetService service;

    @GetMapping("/patients")
    public List<Patient> patients() { return service.patients(); }
    @PostMapping("/patients") @ResponseStatus(HttpStatus.CREATED)
    public Patient creerPatient(@RequestBody Patient p) { return service.creerPatient(p); }
    @GetMapping("/medecins")
    public List<Medecin> medecins() { return service.medecins(); }
    @PostMapping("/medecins") @ResponseStatus(HttpStatus.CREATED)
    public Medecin creerMedecin(@RequestBody Medecin m) { return service.creerMedecin(m); }
    @GetMapping("/rendez-vous")
    public List<RendezVous> rendezVous() { return service.rendezVous(); }
    @PostMapping("/rendez-vous") @ResponseStatus(HttpStatus.CREATED)
    public RendezVous creerRendezVous(@RequestBody RdvRequest r) { return service.creerRendezVous(r.dateRdv(), r.statut(), r.patientId(), r.medecinId()); }
    @GetMapping("/consultations")
    public List<Consultation> consultations() { return service.consultations(); }
    @PostMapping("/consultations") @ResponseStatus(HttpStatus.CREATED)
    public Consultation enregistrerConsultation(@RequestBody ConsultationRequest r) { return service.enregistrerConsultation(r.dateConsultation(), r.rapport(), r.rendezVousId()); }
    public record RdvRequest(LocalDate dateRdv, String statut, Long patientId, Long medecinId) {}
    public record ConsultationRequest(LocalDate dateConsultation, String rapport, Long rendezVousId) {}
    }