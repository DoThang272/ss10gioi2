package re.edu.ss10.mapper;

import org.springframework.stereotype.Component;
import re.edu.ss10.dto.response.PatientResponse;
import re.edu.ss10.entity.Patient;

@Component
public class PatientMapper {

    public PatientResponse toResponse(Patient patient) {
        if (patient == null) {
            return null;
        }

        return PatientResponse.builder()
                .id(patient.getId())
                .name(patient.getName())
                .age(patient.getAge())
                .email(patient.getEmail())
                .build();
    }
}