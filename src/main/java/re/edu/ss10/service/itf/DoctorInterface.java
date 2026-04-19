package re.edu.ss10.service.itf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import re.edu.ss10.dto.response.DoctorResponse;

public interface DoctorInterface {

    Page<DoctorResponse> getAllDoctors(Pageable pageable);
    DoctorResponse getDoctorById(Long id);
}
