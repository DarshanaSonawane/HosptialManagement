package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Doctor;
import com.example.demo.model.Patient;

@RestController
@RequestMapping("/api/v1/doctor")
public class DoctorController {
	

	
	@GetMapping("/all")
	public List<Doctor> getAllPatients()
	{
		System.out.println("fetching the patient ");
		
		return null;
		
		
	}
	
	@PostMapping("/add")
	public Doctor createPatient(@RequestBody  Doctor doctor) {
		
		System.out.println("Creating patient");
		
		return doctor;
		
		
	}
	
	
	@GetMapping("/{id}")
	public Doctor getPatientById(@PathVariable Long id) {
		
		System.out.println("Fetching id by Id");
		return null;
	}
	

	@PutMapping("/{id}")
	public Doctor updatePatientById(@PathVariable Long id) {
		
		System.out.println("Fetching id by Id");
		return null;
	}
	
	
	

}
