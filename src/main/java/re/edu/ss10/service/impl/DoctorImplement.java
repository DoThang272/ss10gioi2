package re.edu.ss10.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import re.edu.ss10.dto.response.DoctorResponse;
import re.edu.ss10.entity.Doctor;
import re.edu.ss10.exception.ResourceNotFoundException;
import re.edu.ss10.mapper.DoctorMapper;
import re.edu.ss10.repository.DoctorRepository;
import re.edu.ss10.service.itf.DoctorInterface;

@Service
@RequiredArgsConstructor
public class DoctorImplement implements DoctorInterface {
    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;

    @Override
    public Page<DoctorResponse> getAllDoctors(Pageable pageable) {
        return doctorRepository.getAllDoctors(pageable)
                .map(doctorMapper::toResponse);
    }

    @Override
    public DoctorResponse getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bác sĩ với id: " + id));

        return doctorMapper.toResponse(doctor);
    }
}
