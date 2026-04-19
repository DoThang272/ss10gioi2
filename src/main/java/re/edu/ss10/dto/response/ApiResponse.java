package re.edu.ss10.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    private String status;   // success | error
    private int code;        // 200, 404, 500...
    private String message;  // mô tả
    private T data;          // dữ liệu chính
    private Meta meta;       // thông tin phụ, ví dụ phân trang
}