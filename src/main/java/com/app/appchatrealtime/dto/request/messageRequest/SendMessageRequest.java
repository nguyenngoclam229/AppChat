package com.app.appchatrealtime.dto.request.messageRequest;

import com.app.appchatrealtime.enums.MessageType;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SendMessageRequest {

    @NotNull(message = "ID phòng không được để trống")
    Long roomId;

    // Nội dung tin nhắn (có thể null nếu chỉ gửi file)
    String content;

    @Builder.Default
    MessageType type = MessageType.TEXT;

    // Nếu là reply thì truyền id tin nhắn gốc
    Long replyToId;
}
