package re.edu.ss10.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.ss10.dto.response.ApiResponse;
import re.edu.ss10.dto.response.DoctorResponse;
import re.edu.ss10.dto.response.Meta;
import re.edu.ss10.service.itf.DoctorInterface;
import re.edu.ss10.util.ResponseUtil;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor

public class DoctorController {

    private final DoctorInterface doctorInterface;

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllDoctors(Pageable pageable) {
        Page<DoctorResponse> page = doctorInterface.getAllDoctors(pageable);

        Meta meta = Meta.builder()
                .total(page.getTotalElements())
                .page(page.getNumber() + 1)
                .size(page.getSize())
                .build();

        return ResponseEntity.ok(
                ResponseUtil.success(page.getContent(), "Lấy danh sách bác sĩ thành công", meta)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorResponse>> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ResponseUtil.success(
                        doctorInterface.getDoctorById(id),
                        "Lấy thông tin bác sĩ thành công"
                )
        );
    }
}
