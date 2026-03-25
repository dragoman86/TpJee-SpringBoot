package tn.iteam.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

// POJO ----> Java Bean--> Entity
@Entity
@Setter @Getter @NoArgsConstructor @AllArgsConstructor @ToString
public class Patient {
    /**
     * AUTO par defaut
     * IDENTITY : MySQL (Hibernate insert puis recupere l'ID)
     * SEQUENCE : ORACLE, PostgreSQl (Moi cree la sequence)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private LocalDate dateNaissance;
    private boolean malade;
    @OneToMany(mappedBy = "patient", fetch = FetchType.LAZY)
    private List<RendezVous> rendezVous;
}
