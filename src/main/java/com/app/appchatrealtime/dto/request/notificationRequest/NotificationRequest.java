package com.app.appchatrealtime.dto.request.notificationRequest;

import com.app.appchatrealtime.enums.NotificationType;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NotificationRequest {

    @NotNull(message = "ID người nhận không được để trống")
    Long userId;

    // Phòng liên quan (nullable với một số loại thông báo)
    Long roomId;

    // Tin nhắn kích hoạt thông báo (chỉ có với NEW_MESSAGE)
    Long messageId;

    @NotNull(message = "Loại thông báo không được để trống")
    NotificationType type;

    String content;
}
