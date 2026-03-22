package E_.Health_Management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import E_.Health_Management.model.Doctor;
import E_.Health_Management.model.Patient;
import E_.Health_Management.model.UserData;
import E_.Health_Management.repository.DoctorRepository;
import E_.Health_Management.repository.PatientRepository;
import E_.Health_Management.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    public String registerUser(UserData user) {
        Optional<UserData> existing = userRepository.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            return "Email already registered!";
        }
        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        UserData savedUser = userRepository.save(user);

        // Auto-create Doctor or Patient profile linked to the user
        if ("DOCTOR".equalsIgnoreCase(savedUser.getRole())) {
            Doctor doctor = new Doctor();
            doctor.setUser(savedUser);
            doctor.setName(savedUser.getUsername());
            doctor.setContact(savedUser.getContactno());
            doctorRepository.save(doctor);
        } else if ("PATIENT".equalsIgnoreCase(savedUser.getRole())) {
            Patient patient = new Patient();
            patient.setUser(savedUser);
            patient.setName(savedUser.getUsername());
            patientRepository.save(patient);
        }

        return "User registered successfully";
    }

    public Optional<UserData> loginUser(String email, String password) {
        Optional<UserData> user = userRepository.findByEmail(email);
        if (user.isPresent() && passwordEncoder.matches(password, user.get().getPassword())) {
            return user;
        }
        return Optional.empty();
    }

    public Optional<UserData> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public List<UserData> getAllUsers() {
        return userRepository.findAll();
    }

    public boolean updateUser(Long id, UserData userDetails) {
        Optional<UserData> existingUser = userRepository.findById(id);
        if (existingUser.isPresent()) {
            UserData user = existingUser.get();
            user.setUsername(userDetails.getUsername());
            user.setEmail(userDetails.getEmail());
            user.setPassword(userDetails.getPassword());
            user.setRole(userDetails.getRole());
            user.setContactno(userDetails.getContactno());
            userRepository.save(user);
            return true;
        }
        return false;
    }

    public boolean deleteUser(Long id) {
        Optional<UserData> user = userRepository.findById(id);
        if (user.isPresent()) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
