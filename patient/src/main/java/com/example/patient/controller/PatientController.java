package com.example.patient.controller;

import org.springframework.web.bind.annotation.*;

import com.example.patient.model.Patient;
import com.example.patient.service.PatientService;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return service.addPatient(patient);
    }

    @GetMapping
    public List<Patient> getPatients() {
        return service.getAllPatients();
    }

    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable int id,
                                 @RequestBody Patient patient) {
        return service.updatePatient(id, patient);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable int id) {
        service.deletePatient(id);
    }

    }
