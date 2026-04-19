package re.edu.ss10.mapper;

import org.springframework.stereotype.Component;
import re.edu.ss10.dto.response.DoctorResponse;
import re.edu.ss10.entity.Doctor;

@Component
public class DoctorMapper {

    public DoctorResponse toResponse(Doctor doctor) {
        if (doctor == null) {
            return null;
        }

        return DoctorResponse.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .specialization(doctor.getSpecialization())
                .email(doctor.getEmail())
                .phone(doctor.getPhone())
                .build();
    }
}