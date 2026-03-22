package E_.Health_Management.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import E_.Health_Management.model.Doctor;
import E_.Health_Management.service.DoctorService;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = { "http://localhost:3000", "http://localhost:5173" }, allowCredentials = "true")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> addDoctor(@RequestBody Doctor doctor) {
        doctorService.saveDoctor(doctor);
        return ResponseEntity.ok("Doctor registered successfully");
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        Optional<Doctor> doctor = doctorService.getDoctorById(id);
        return doctor.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Doctor> getDoctorByUserId(@PathVariable Long userId) {
        Optional<Doctor> doctor = doctorService.getDoctorByUserId(userId);
        return doctor.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<String> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctorDetails) {
        // (Further logic could be added to ensure a DOCTOR can only update their own
        // profile)
        boolean updated = doctorService.updateDoctor(id, doctorDetails);
        if (updated) {
            return ResponseEntity.ok("Doctor updated successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteDoctor(@PathVariable Long id) {
        boolean deleted = doctorService.deleteDoctor(id);
        if (deleted) {
            return ResponseEntity.ok("Doctor deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /** Returns only the schedule (days + time slots) for a given doctor. */
    @GetMapping("/{id}/availability")
    public ResponseEntity<Map<String, Object>> getDoctorAvailability(@PathVariable Long id) {
        Optional<Doctor> doctor = doctorService.getDoctorById(id);
        if (doctor.isEmpty())
            return ResponseEntity.notFound().build();
        Map<String, Object> result = new HashMap<>();
        result.put("availableDays", doctor.get().getAvailableDays());
        result.put("availableTimeSlots", doctor.get().getAvailableTimeSlots());
        return ResponseEntity.ok(result);
    }

    /** Updates only the schedule (days + time slots) for a given doctor. */
    @PutMapping("/{id}/availability")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<String> updateDoctorAvailability(
            @PathVariable Long id,
            @RequestBody Map<String, Object> body) {
        Optional<Doctor> optDoctor = doctorService.getDoctorById(id);
        if (optDoctor.isEmpty())
            return ResponseEntity.notFound().build();
        Doctor incoming = optDoctor.get();
        if (body.containsKey("availableDays")) {
            @SuppressWarnings("unchecked")
            List<String> days = (List<String>) body.get("availableDays");
            incoming.setAvailableDays(days != null ? days : new java.util.ArrayList<>());
        }
        if (body.containsKey("availableTimeSlots")) {
            @SuppressWarnings("unchecked")
            List<String> slots = (List<String>) body.get("availableTimeSlots");
            incoming.setAvailableTimeSlots(slots != null ? slots : new java.util.ArrayList<>());
        }
        // Route through updateDoctor so @Transactional + clear+addAll logic applies
        boolean updated = doctorService.updateDoctor(id, incoming);
        return updated
                ? ResponseEntity.ok("Availability updated successfully")
                : ResponseEntity.notFound().build();
    }
}
