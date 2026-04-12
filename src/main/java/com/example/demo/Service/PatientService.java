package com.example.demo.Service;

import java.util.Optional;                          // ✅ keep

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
                                                    // ✅ removed unused imports
import com.example.demo.Repository.PatientRepository;
import com.example.demo.model.Patient;

@Service
public class PatientService {

    private static final Logger logger = LoggerFactory.getLogger(PatientService.class);

    @Autowired
    private PatientRepository patientrepo;

    // GET ALL
    public Page<Patient> getAllPatient(int page, int size) {
        try {
            logger.info("Fetching all patients - page:{} size:{}", page, size);
            PageRequest pageable = PageRequest.of(page, size);
            return patientrepo.findAll(pageable);
        } catch (Exception e) {
            logger.error("Error occurred while fetching all patients: {}", e.getMessage());
            return null;
        }
    }

    // GET BY ID
    public Patient getPatientById(Long id) {
        try {
            logger.info("Fetching patient with id: {}", id);
            Optional<Patient> patient = patientrepo.findById(id);

            if (patient.isPresent()) {
                return patient.get();
            } else {
                logger.warn("Patient not found with id: {}", id);
                return null;
            }
        } catch (Exception e) {
            logger.error("Error occurred while fetching patient with id {}: {}", id, e.getMessage());
            return null;
        }
    }

    // CREATE ✅ return save() result, not p
    public Patient createPatient(Patient p) {
        try {
            logger.info("Creating new patient: {}", p.getName());
            return patientrepo.save(p);  // ✅ save() returns object with generated ID
        } catch (Exception e) {
            logger.error("Error occurred while creating patient: {}", e.getMessage());
            return null;
        }
    }

    // DELETE
    public void deletePatient(Long id) {
        try {
            logger.info("Deleting patient with id: {}", id);
            patientrepo.deleteById(id);
        } catch (Exception e) {
            logger.error("Error occurred while deleting patient with id {}: {}", id, e.getMessage());
        }
    }

    // UPDATE ✅ return save() result
    public Patient updatePatient(Long id, Patient updatedPatient) {
        try {
            logger.info("Updating patient with id: {}", id);
            Optional<Patient> existing = patientrepo.findById(id);

            if (existing.isPresent()) {
                Patient patient = existing.get();
                patient.setName(updatedPatient.getName());
                patient.setAge(updatedPatient.getAge());
                patient.setEmail(updatedPatient.getEmail());
                return patientrepo.save(patient);  // ✅ return saved result
            } else {
                logger.warn("Patient not found with id: {}", id);
                return null;
            }
        } catch (Exception e) {
            logger.error("Error occurred while updating patient with id {}: {}", id, e.getMessage());
            return null;
        }
    }
}