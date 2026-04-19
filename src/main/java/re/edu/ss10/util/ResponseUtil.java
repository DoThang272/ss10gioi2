package re.edu.ss10.util;

import re.edu.ss10.dto.response.ApiResponse;
import re.edu.ss10.dto.response.Meta;

public class ResponseUtil {
    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .status("success")
                .code(200)
                .message(message)
                .data(data)
                .meta(null)
                .build();
    }

    public static <T> ApiResponse<T> success(T data, String message, Meta meta) {
        return ApiResponse.<T>builder()
                .status("success")
                .code(200)
                .message(message)
                .data(data)
                .meta(meta)
                .build();
    }

    public static <T> ApiResponse<T> created(T data, String message) {
        return ApiResponse.<T>builder()
                .status("success")
                .code(201)
                .message(message)
                .data(data)
                .meta(null)
                .build();
    }

    public static ApiResponse<Void> error(int code, String message) {
        return ApiResponse.<Void>builder()
                .status("error")
                .code(code)
                .message(message)
                .data(null)
                .meta(null)
                .build();
    }
}