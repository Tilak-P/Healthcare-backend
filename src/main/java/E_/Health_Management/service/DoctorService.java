package E_.Health_Management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import E_.Health_Management.model.Doctor;
import E_.Health_Management.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public void saveDoctor(Doctor doctor) {
        doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecializationIgnoreCase(specialization);
    }

    @Transactional
    public boolean updateDoctor(Long id, Doctor updatedDoctor) {
        Optional<Doctor> existingDoctor = doctorRepository.findById(id);
        if (existingDoctor.isPresent()) {
            Doctor doctor = existingDoctor.get();
            doctor.setName(updatedDoctor.getName());
            doctor.setSpecialization(updatedDoctor.getSpecialization());
            doctor.setExperience(updatedDoctor.getExperience());
            doctor.setContact(updatedDoctor.getContact());
            doctor.setAvailability(updatedDoctor.getAvailability());
            // @ElementCollection: must mutate the managed collection in-place,
            // NOT replace the reference — otherwise Hibernate throws.
            if (updatedDoctor.getAvailableDays() != null) {
                doctor.getAvailableDays().clear();
                doctor.getAvailableDays().addAll(updatedDoctor.getAvailableDays());
            }
            if (updatedDoctor.getAvailableTimeSlots() != null) {
                doctor.getAvailableTimeSlots().clear();
                doctor.getAvailableTimeSlots().addAll(updatedDoctor.getAvailableTimeSlots());
            }
            doctorRepository.save(doctor);
            return true;
        }
        return false;
    }

    public boolean deleteDoctor(Long id) {
        Optional<Doctor> existingDoctor = doctorRepository.findById(id);
        if (existingDoctor.isPresent()) {
            doctorRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Doctor> getDoctorByUserId(Long userId) {
        return doctorRepository.findByUserId(userId);
    }
}
