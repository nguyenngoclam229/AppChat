package com.app.appchatrealtime.dto.request.attachmentRequest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AttachmentRequest {

    @NotNull(message = "ID tin nhắn không được để trống")
    Long messageId;

    @NotBlank(message = "URL file không được để trống")
    String fileUrl;

    @NotBlank(message = "Tên file không được để trống")
    String fileName;

    // MIME type: image/jpeg, application/pdf, ...
    String fileType;

    // Kích thước file (bytes)
    Long fileSize;

    // Chỉ có khi file là ảnh
    String thumbnailUrl;
}
