package tn.iteam.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iteam.entities.Consultation;
import tn.iteam.entities.Patient;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
}
 