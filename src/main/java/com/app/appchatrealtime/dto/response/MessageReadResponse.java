package com.app.appchatrealtime.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MessageReadResponse {

    Long id;
    Long messageId;
    UserResponse user;
    LocalDateTime readAt;
}
