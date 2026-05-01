package com.app.appchatrealtime.dto.request.messageRequest;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateMessageRequest {

    @NotBlank(message = "Nội dung tin nhắn không được để trống")
    String content;
}
