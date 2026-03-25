package tn.iteam.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iteam.entities.Medecin;
import tn.iteam.entities.Patient;

public interface MedecinRepository extends JpaRepository<Medecin, Long> {
}
 