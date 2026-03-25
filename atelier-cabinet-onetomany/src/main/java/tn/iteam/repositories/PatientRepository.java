package tn.iteam.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iteam.entities.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}