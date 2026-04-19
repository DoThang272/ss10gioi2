package re.edu.ss10.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.ss10.dto.request.PatientRequest;
import re.edu.ss10.dto.response.ApiResponse;
import re.edu.ss10.dto.response.Meta;
import re.edu.ss10.dto.response.PatientResponse;
import re.edu.ss10.service.itf.PatientService;
import re.edu.ss10.util.ResponseUtil;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllPatients(Pageable pageable) {
        Page<PatientResponse> page = patientService.getAllPatients(pageable);

        Meta meta = Meta.builder()
                .total(page.getTotalElements())
                .page(page.getNumber() + 1)
                .size(page.getSize())
                .build();

        return ResponseEntity.ok(
                ResponseUtil.success(page.getContent(), "Lấy danh sách bệnh nhân thành công", meta)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ResponseUtil.success(
                        patientService.getPatientById(id),
                        "Lấy thông tin bệnh nhân thành công"
                )
        );
    }
}