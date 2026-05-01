package com.app.appchatrealtime.dto.response;

import com.app.appchatrealtime.enums.MessageType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MessageResponse {

    Long id;
    Long roomId;

    // Thông tin người gửi
    UserResponse sender;

    // Tin nhắn được reply (chỉ có id + nội dung tóm tắt để tránh đệ quy)
    ReplyMessageResponse replyTo;

    String content;
    MessageType type;
    Boolean isDeleted;
    Boolean isEdited;

    List<AttachmentResponse> attachments;

    // Số người đã đọc
    Integer readCount;

    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
