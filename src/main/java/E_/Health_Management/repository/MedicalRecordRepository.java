package E_.Health_Management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import E_.Health_Management.model.MedicalRecord;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    List<MedicalRecord> findByPatientId(Long patientId);
}
