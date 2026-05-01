package com.app.appchatrealtime.dto.request.roomMemberRequest;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AddMemberRequest {

    @NotNull(message = "ID phòng không được để trống")
    Long roomId;

    @NotNull(message = "Danh sách thành viên không được để trống")
    List<Long> userIds;
}
