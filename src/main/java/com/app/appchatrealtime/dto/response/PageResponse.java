package com.app.appchatrealtime.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

/**
 * DTO cho phân trang.
 * Dùng khi trả về danh sách có phân trang (ví dụ: lịch sử tin nhắn).
 *
 * @param <T> Kiểu dữ liệu của từng phần tử
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PageResponse<T> {

    List<T> content;

    // Trang hiện tại (0-indexed)
    int page;

    // Số phần tử mỗi trang
    int size;

    // Tổng số phần tử
    long totalElements;

    // Tổng số trang
    int totalPages;

    boolean last;
}
