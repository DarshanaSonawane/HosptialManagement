package com.example.demo.controller;

// ✅ removed unused import java.util.List

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.PatientService;
import com.example.demo.model.Patient;

@RestController
@RequestMapping("/api/v1/patients")
public class patientController {

    @Autowired
    private PatientService patientservice;

    @GetMapping("/all")
    public Page<Patient> getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "2") int size) {
        return patientservice.getAllPatient(page, size);
    }

    @PostMapping("/add")
    public Patient createPatient(@RequestBody Patient p) {
        return patientservice.createPatient(p);
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientservice.getPatientById(id);
    }

    @PutMapping("/{id}")
    public Patient updatePatientById(@PathVariable Long id, @RequestBody Patient updatedPatient) {
        return patientservice.updatePatient(id, updatedPatient);
    }

    @DeleteMapping("/{id}")
    public void deletePatientById(@PathVariable Long id) {
        patientservice.deletePatient(id);
    }
}