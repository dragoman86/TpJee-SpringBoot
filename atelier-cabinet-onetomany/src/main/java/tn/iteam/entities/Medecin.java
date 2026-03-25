package tn.iteam.entities;

import jakarta.persistence.*;
import lombok.*;
import tn.iteam.enums.SpecialiteMDC;

import java.time.LocalDate;
import java.util.Collection;

// POJO ----> Java Bean
@Entity
@Setter @Getter @NoArgsConstructor @AllArgsConstructor @ToString
public class Medecin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private SpecialiteMDC specialite;
    private String email;
    @OneToMany(mappedBy = "medecin", fetch = FetchType.LAZY)
    private Collection<RendezVous> rendezVous;
}
