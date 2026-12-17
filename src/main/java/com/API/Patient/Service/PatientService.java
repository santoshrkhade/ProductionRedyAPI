package com.API.Patient.Service;

import com.API.Patient.DTO.PatientCreateRequest;
import com.API.Patient.DTO.PatientPatchRequest;
import com.API.Patient.DTO.PatientResponse;
import com.API.Patient.DTO.PatientUpdateRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PatientService {

    PatientResponse createPatient(PatientCreateRequest request);

    Page<PatientResponse> getAllPatients(Pageable pageable);

    PatientResponse getPatientById(Long id);


    PatientResponse updatePatient(Long id, PatientUpdateRequest request);

    PatientResponse patchPatient(Long id, PatientPatchRequest request);

    void deletePatient(Long id);

    @Nullable List<PatientResponse> searchPatientsByName(String name);

    //Search and filter methods


}