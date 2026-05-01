package com.app.appchatrealtime.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "message_reads",
        uniqueConstraints = @UniqueConstraint(
                name = "uq_message_read",
                columnNames = {"message_id", "user_id"}
        ),
        indexes = {
                @Index(name = "idx_message_reads_user", columnList = "user_id")
        }
)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MessageRead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "message_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Message message;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    User user;

    // Thời điểm user đọc tin nhắn này
    @Column(name = "read_at", nullable = false)
    @Builder.Default
    LocalDateTime readAt = LocalDateTime.now();
}
