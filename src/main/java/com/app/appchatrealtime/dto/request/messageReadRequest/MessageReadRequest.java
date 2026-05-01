package com.app.appchatrealtime.dto.request.messageReadRequest;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MessageReadRequest {

    @NotNull(message = "ID tin nhắn không được để trống")
    Long messageId;

    @NotNull(message = "ID người dùng không được để trống")
    Long userId;
}
