package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Bill;
import com.example.demo.model.Patient;

@RestController
@RequestMapping("/api/v1/bill")
public class BillController {
	

	
	@GetMapping("/all")
	public List<Bill> getAllPatients()
	{
		System.out.println("fetching the patient ");
		
		return null;
		
		
	}
	
	@PostMapping("/add")
	public Bill createPatient(@RequestBody Bill bill) {
		
		System.out.println("Creating patient");
		
		return bill;
		
		
	}
	
	
	@GetMapping("/{id}")
	public Bill getPatientById(@PathVariable Long id) {
		
		System.out.println("Fetching id by Id");
		return null;
	}
	

	@PutMapping("/{id}")
	public Bill updatePatientById(@PathVariable Long id) {
		
		System.out.println("Fetching id by Id");
		return null;
	}
	
	
	

}
