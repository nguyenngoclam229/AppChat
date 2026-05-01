package com.app.appchatrealtime.dto.response;

import com.app.appchatrealtime.enums.NotificationType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NotificationResponse {

    Long id;

    // Người nhận thông báo
    Long userId;

    // Thông tin phòng liên quan (có thể null)
    Long roomId;
    String roomName;

    // Thông tin tin nhắn kích hoạt (chỉ có với NEW_MESSAGE)
    Long messageId;

    NotificationType type;
    String content;
    Boolean isRead;
    LocalDateTime createdAt;
}
