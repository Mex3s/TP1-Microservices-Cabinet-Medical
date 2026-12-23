package ma.fsr.tp1.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Medecin {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String specialite;
    private String email;
}
