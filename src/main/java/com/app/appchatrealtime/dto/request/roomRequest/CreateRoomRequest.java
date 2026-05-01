package com.app.appchatrealtime.dto.request.roomRequest;

import com.app.appchatrealtime.enums.RoomType;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateRoomRequest {

    // Tên phòng — bắt buộc với GROUP, null với DIRECT
    String name;

    @NotNull(message = "Loại phòng không được để trống")
    RoomType type;

    // Mô tả nhóm (chỉ GROUP)
    String description;

    // Ảnh đại diện nhóm (chỉ GROUP)
    String avatarUrl;

    // Danh sách userId được mời vào phòng (ngoài người tạo)
    List<Long> memberIds;
}
