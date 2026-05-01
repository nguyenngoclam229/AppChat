package com.app.appchatrealtime.dto.request.roomMemberRequest;

import com.app.appchatrealtime.enums.MemberRole;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateMemberRoleRequest {

    @NotNull(message = "ID người dùng không được để trống")
    Long userId;

    @NotNull(message = "Vai trò không được để trống")
    MemberRole role;
}
