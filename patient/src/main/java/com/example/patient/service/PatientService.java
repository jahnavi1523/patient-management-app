package com.example.patient.service;

import com.example.patient.model.Patient;
import com.example.patient.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repo;

    public PatientService(PatientRepository repo) {
        this.repo = repo;
    }

    public Patient addPatient(Patient p) {
        return repo.save(p);
    }

    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    public Patient updatePatient(int id, Patient p) {
        p.setId(id);
        return repo.save(p);
    }

    public void deletePatient(int id) {
        repo.deleteById(id);
    }
}
