package com.app.appchatrealtime.dto.response;

import com.app.appchatrealtime.enums.MessageType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

/**
 * DTO nhỏ gọn đại diện cho tin nhắn được reply.
 * Tránh vòng lặp vô hạn khi serialize MessageResponse lồng nhau.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ReplyMessageResponse {

    Long id;
    String senderName;
    String senderAvatarUrl;
    String content;
    MessageType type;
    LocalDateTime createdAt;
}
