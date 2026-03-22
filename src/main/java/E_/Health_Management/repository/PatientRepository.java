package E_.Health_Management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import E_.Health_Management.model.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    java.util.Optional<Patient> findByUserId(Long userId);
}
