package com.app.appchatrealtime.dto.response;

import com.app.appchatrealtime.enums.RoomType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoomResponse {

    Long id;
    String name;
    RoomType type;
    String description;
    String avatarUrl;

    // Người tạo phòng
    UserResponse createdBy;

    // Tin nhắn cuối để hiển thị preview
    MessageResponse lastMessage;

    // Số tin nhắn chưa đọc của người dùng hiện tại
    Integer unreadCount;

    // Danh sách thành viên (có thể giới hạn số lượng trả về)
    List<RoomMemberResponse> members;

    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
