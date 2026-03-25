package tn.iteam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tn.iteam.entities.Patient;
import tn.iteam.repositories.PatientRepository;

import java.time.LocalDate;
import java.util.stream.Stream;

@SpringBootApplication
public class AtelierCabinetOnetomanyApplication {

    public static void main(String[] args) {
        SpringApplication.run(AtelierCabinetOnetomanyApplication.class, args);
        System.out.println("**********Serveur lancé avec succès!***********");
    }
    @Bean
    public CommandLineRunner initData(PatientRepository patientRepository) {
        return args -> {
            // Ajout des patients
            Stream.of("Walid", "Ridha", "Khayri", "Rayen")
                    .forEach(name->{
                        Patient patient = new Patient();
                        patient.setNom(name);
                        patient.setDateNaissance(LocalDate.now());
                        patient.setMalade(Math.random()>0.5?true:false);
                        patientRepository.save(patient);
                    });
        };
    }


}
