package com.app.appchatrealtime.entity;

import com.app.appchatrealtime.enums.MemberRole;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "room_members",
        // Mỗi user chỉ có thể tham gia một phòng một lần
        uniqueConstraints = @UniqueConstraint(
                name = "uq_room_member",
                columnNames = {"room_id", "user_id"}
        )
)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoomMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Room room;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    @Builder.Default
    MemberRole role = MemberRole.MEMBER;

    // Thời điểm user tham gia phòng
    @CreationTimestamp
    @Column(name = "joined_at", updatable = false)
    LocalDateTime joinedAt;

    // Dùng để tính unread count:
    // SELECT COUNT(*) FROM messages WHERE room_id = ? AND created_at > lastReadAt
    @Column(name = "last_read_at")
    LocalDateTime lastReadAt;

    // User có bị mute thông báo của phòng này không
    @Column(name = "is_muted", nullable = false)
    @Builder.Default
    Boolean isMuted = false;
}
