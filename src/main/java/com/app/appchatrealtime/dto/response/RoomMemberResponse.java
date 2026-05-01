package com.app.appchatrealtime.dto.response;

import com.app.appchatrealtime.enums.MemberRole;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoomMemberResponse {

    Long id;
    UserResponse user;
    MemberRole role;
    LocalDateTime joinedAt;
    LocalDateTime lastReadAt;
    Boolean isMuted;
}
