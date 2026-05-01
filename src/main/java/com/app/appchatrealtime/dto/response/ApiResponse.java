package com.app.appchatrealtime.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Generic API response wrapper.
 * Dùng để đóng gói mọi response trả về cho client theo chuẩn thống nhất.
 *
 * @param <T> Kiểu dữ liệu của phần data
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ApiResponse<T> {

    @Builder.Default
    int code = 200;

    String message;

    T data;

    // Factory methods tiện lợi

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .code(200)
                .message("Thành công")
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .code(200)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> error(int code, String message) {
        return ApiResponse.<T>builder()
                .code(code)
                .message(message)
                .build();
    }
}
