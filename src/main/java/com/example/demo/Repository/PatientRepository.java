package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Patient;


@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {

}
