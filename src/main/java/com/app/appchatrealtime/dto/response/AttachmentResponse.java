package com.app.appchatrealtime.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AttachmentResponse {

    Long id;
    Long messageId;
    String fileUrl;
    String fileName;
    String fileType;
    Long fileSize;
    String thumbnailUrl;
    LocalDateTime createdAt;
}
