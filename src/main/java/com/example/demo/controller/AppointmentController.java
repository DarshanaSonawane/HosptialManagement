package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Appointment;
import com.example.demo.model.Patient;

@RestController
@RequestMapping("/api/v1/appointment")
public class AppointmentController {
	

	
	@GetMapping("/all")
	public List<Appointment> getAllPatients()
	{
		System.out.println("fetching the patient ");
		
		return null;
		
		
	}
	
	@PostMapping("/add")
	public Appointment createPatient(@RequestBody Appointment appointment) {
		
		System.out.println("Creating patient");
		
		return appointment;
		
		
	}
	
	
	@GetMapping("/{id}")
	public Appointment getPatientById(@PathVariable Long id) {
		
		System.out.println("Fetching id by Id");
		return null;
	}
	

	@PutMapping("/{id}")
	public Appointment updatePatientById(@PathVariable Long id) {
		
		System.out.println("Fetching id by Id");
		return null;
	}
	
	
	

}
