package tn.iteam.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iteam.entities.Patient;
import tn.iteam.entities.RendezVous;

public interface RendezvousRepository extends JpaRepository<RendezVous, Long> {
}
 