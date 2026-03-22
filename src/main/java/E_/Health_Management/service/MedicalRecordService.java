package E_.Health_Management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import E_.Health_Management.model.MedicalRecord;
import E_.Health_Management.repository.MedicalRecordRepository;

@Service
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    public MedicalRecord createRecord(MedicalRecord record) {
        return medicalRecordRepository.save(record);
    }

    public MedicalRecord getRecordById(Long id) {
        return medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));
    }

    public List<MedicalRecord> getAllRecords() {
        return medicalRecordRepository.findAll();
    }

    public List<MedicalRecord> getRecordsByPatientId(Long patientId) {
        return medicalRecordRepository.findByPatientId(patientId);
    }

    public MedicalRecord updateRecord(Long id, MedicalRecord updated) {
        MedicalRecord existing = getRecordById(id);
        existing.setDiagnosis(updated.getDiagnosis());
        existing.setPrescription(updated.getPrescription());
        existing.setPatient(updated.getPatient());
        existing.setDoctor(updated.getDoctor());
        existing.setDate(updated.getDate());
        return medicalRecordRepository.save(existing);
    }

    public void deleteRecord(Long id) {
        medicalRecordRepository.deleteById(id);
    }
}
