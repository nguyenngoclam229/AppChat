package com.app.appchatrealtime.dto.request.roomRequest;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateRoomRequest {

    // Chỉ có thể cập nhật thông tin nhóm (GROUP)
    String name;

    String description;

    String avatarUrl;
}
