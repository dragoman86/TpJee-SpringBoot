package tn.iteam.entities;

import jakarta.persistence.*;
import lombok.*;
import tn.iteam.enums.StatusRDV;

import java.time.LocalDate;

@Entity
// POJO ----> Java Bean
@Setter @Getter @NoArgsConstructor @AllArgsConstructor @ToString
public class RendezVous {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateRendezVous;
    private StatusRDV status;
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;// patient_id
    @ManyToOne
    @JoinColumn(name = "medecin_id")
    private Medecin medecin;// patient_id
    @OneToOne(mappedBy = "rendezVous")
    private Consultation consultation;
}
