package com.API.Patient.ServiceImpl;

import com.API.Patient.DTO.PatientCreateRequest;
import com.API.Patient.DTO.PatientPatchRequest;
import com.API.Patient.DTO.PatientResponse;
import com.API.Patient.DTO.PatientUpdateRequest;
import com.API.Patient.Entity.Patient;
import com.API.Patient.Exception.DuplicateEmailException;
import com.API.Patient.Exception.PatientNotFoundException;
import com.API.Patient.Repository.PatientRepository;
import java.util.List;
import java.util.Locale;

import com.API.Patient.Service.PatientService;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public PatientResponse createPatient(PatientCreateRequest request) {
        String normalizedEmail = normalizeEmail(request.email());
        validateEmailForCreate(normalizedEmail);

        Patient patient = new Patient();
        patient.setFullName(request.fullName().trim());
        patient.setDateOfBirth(request.dateOfBirth());
        patient.setGender(request.gender().trim().toUpperCase(Locale.ROOT));
        patient.setPhone(request.phone().trim());
        patient.setEmail(normalizedEmail);

        Patient saved = patientRepository.save(patient);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PatientResponse> getAllPatients(Pageable pageable) {


        return patientRepository.findAll(pageable)
                .map(this::toResponse);

    }

    @Override
    @Transactional(readOnly = true)
    public PatientResponse getPatientById(Long id) {
        Patient patient = findEntityById(id);
        return toResponse(patient);
    }

    @Override
    public PatientResponse updatePatient(Long id, PatientUpdateRequest request) {
        Patient existing = findEntityById(id);
        String normalizedEmail = normalizeEmail(request.email());
        validateEmailForUpdate(normalizedEmail, id);

        existing.setFullName(request.fullName().trim());
        existing.setDateOfBirth(request.dateOfBirth());
        existing.setGender(request.gender().trim().toUpperCase(Locale.ROOT));
        existing.setPhone(request.phone().trim());
        existing.setEmail(normalizedEmail);

        Patient updated = patientRepository.save(existing);
        return toResponse(updated);
    }

    @Override
    public PatientResponse patchPatient(Long id, PatientPatchRequest request) {
        Patient existing = findEntityById(id);

        if (request.fullName() != null) {
            existing.setFullName(request.fullName().trim());
        }
        if (request.dateOfBirth() != null) {
            existing.setDateOfBirth(request.dateOfBirth());
        }
        if (request.gender() != null) {
            existing.setGender(request.gender().trim().toUpperCase(Locale.ROOT));
        }
        if (request.phone() != null) {
            existing.setPhone(request.phone().trim());
        }
        if (request.email() != null) {
            String normalizedEmail = normalizeEmail(request.email());
            validateEmailForUpdate(normalizedEmail, id);
            existing.setEmail(normalizedEmail);
        }

        Patient updated = patientRepository.save(existing);
        return toResponse(updated);
    }

    @Override
    public void deletePatient(Long id) {
        Patient existing = findEntityById(id);
        patientRepository.delete(existing);
    }

    @Override
    public @Nullable List<PatientResponse> searchPatientsByName(String name) {


        return patientRepository.findByFullNameContainingIgnoreCase(name)
                .stream()
                .map(this::toResponse)
                //.map(p-> this.toResponse(p))
                .toList();
    }


    private void validateEmailForCreate(String email) {
        if (email != null && patientRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(email);
        }
    }

    private void validateEmailForUpdate(String email, Long currentPatientId) {
        if (email != null && patientRepository.existsByEmailIgnoreCaseAndIdNot(email, currentPatientId)) {
            throw new DuplicateEmailException(email);
        }
    }

    private String normalizeEmail(String email) {
        if (email == null) {
            return null;
        }
        String trimmed = email.trim().toLowerCase(Locale.ROOT);
        return trimmed.isEmpty() ? null : trimmed;
    }

    private Patient findEntityById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));
    }

    private PatientResponse toResponse(Patient patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getFullName(),
                patient.getDateOfBirth(),
                patient.getGender(),
                patient.getPhone(),
                patient.getEmail()
        );
    }
}