package E_.Health_Management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import E_.Health_Management.model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    java.util.List<Appointment> findByPatientId(Long patientId);

    java.util.List<Appointment> findByDoctorId(Long doctorId);
}
