package re.edu.ss10.service.itf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import re.edu.ss10.dto.response.PatientResponse;


public interface PatientService {

    Page<PatientResponse> getAllPatients(Pageable pageable);
    PatientResponse getPatientById(Long id);
}
