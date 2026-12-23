# TP1 - Cabinet medical monolithique

Application Spring Boot organisee en couches : web, service, repository et domain. La base H2 en memoire est recreee au demarrage et supprimee a l'arret.

## Demarrage
Java 17 et Maven : `mvn spring-boot:run`. API : http://localhost:8080/api.
Console H2 : http://localhost:8080/h2-console ; JDBC : jdbc:h2:mem:cabinetMedicalTp1DB ; utilisateur : sa ; mot de passe vide.

## API REST
GET et POST : /api/patients, /api/medecins, /api/rendez-vous, /api/consultations.
POST utilise Content-Type: application/json et renvoie 201 en cas de creation. Dates : AAAA-MM-JJ.

## Exemples de corps JSON
Patient : {"nom":"Amina","dateNaissance":"1990-01-15","genre":"F","telephone":"0600000000"}
Medecin : {"nom":"Dr Karim","specialite":"Generaliste","email":"karim@example.test"}
Rendez-vous : {"dateRdv":"2026-12-24","statut":"PLANIFIE","patientId":1,"medecinId":1}
Consultation : {"dateConsultation":"2026-12-24","rapport":"Consultation realisee","rendezVousId":1}

Creer le patient et le medecin, puis utiliser leurs identifiants renvoyes pour le rendez-vous. Utiliser l'identifiant du rendez-vous pour la consultation.
Un rendez-vous ne peut avoir qu'une consultation. Les champs obligatoires invalides donnent 400 et les references inexistantes 404.