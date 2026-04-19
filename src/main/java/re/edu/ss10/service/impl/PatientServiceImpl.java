package re.edu.ss10.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import re.edu.ss10.dto.request.PatientRequest;
import re.edu.ss10.dto.response.PatientResponse;
import re.edu.ss10.entity.Patient;
import re.edu.ss10.exception.BadRequestException;
import re.edu.ss10.exception.ResourceNotFoundException;
import re.edu.ss10.mapper.PatientMapper;
import re.edu.ss10.repository.PatientRepository;
import re.edu.ss10.service.itf.PatientService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    public Page<PatientResponse> getAllPatients(Pageable pageable) {
        return patientRepository.getAllPatients(pageable)
                .map(patientMapper::toResponse);
    }

    @Override
    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bệnh nhân với id: " + id));

        return patientMapper.toResponse(patient);
    }
}
