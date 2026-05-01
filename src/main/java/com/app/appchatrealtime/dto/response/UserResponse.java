package com.app.appchatrealtime.dto.response;

import com.app.appchatrealtime.enums.UserStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {

    Long id;
    String username;
    String email;
    String fullName;
    String avatarUrl;
    UserStatus status;
    LocalDateTime lastSeen;
    LocalDateTime createdAt;
}
