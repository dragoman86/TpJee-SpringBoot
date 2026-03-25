package tn.iteam.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

// POJO ----> Java Bean
@Entity
@Setter @Getter @NoArgsConstructor @AllArgsConstructor @ToString
public class Consultation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateConsultation;
    private String rapport;
    private double prixConsultation;
    @OneToOne
    private RendezVous rendezVous;
}
