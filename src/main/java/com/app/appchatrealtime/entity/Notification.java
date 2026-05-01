package com.app.appchatrealtime.entity;

import com.app.appchatrealtime.enums.NotificationType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "notifications",
        indexes = {
                // Query thường là: lấy tất cả thông báo chưa đọc của user, sắp xếp mới nhất
                @Index(name = "idx_notifications_user_read", columnList = "user_id, is_read, created_at DESC")
        }
)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    Long id;

    // Người nhận thông báo
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    User user;

    // Phòng liên quan (có thể null với một số loại thông báo)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Room room;

    // Tin nhắn kích hoạt thông báo (chỉ có với NEW_MESSAGE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "message_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Message message;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    NotificationType type;

    // Nội dung hiển thị cho người dùng
    // VD: "Nguyễn A vừa gửi tin nhắn trong nhóm Dev Team"
    @Column(name = "content", length = 500)
    String content;

    @Column(name = "is_read", nullable = false)
    @Builder.Default
    Boolean isRead = false;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    LocalDateTime createdAt;
}
