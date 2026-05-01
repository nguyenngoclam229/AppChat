package com.app.appchatrealtime.entity;

import com.app.appchatrealtime.enums.RoomType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rooms")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    Long id;

    // Chỉ có ở GROUP, DIRECT thì null
    @Column(name = "name", length = 100)
    String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    RoomType type;

    // Chỉ có ở GROUP
    @Column(name = "description", length = 300)
    String description;

    // Ảnh đại diện nhóm (chỉ GROUP)
    @Column(name = "avatar_url", length = 500)
    String avatarUrl;

    // Người tạo phòng
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    User createdBy;

    // Tin nhắn cuối cùng — dùng để hiển thị preview ở danh sách phòng
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "last_message_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Message lastMessage;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    LocalDateTime updatedAt;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    List<RoomMember> members = new ArrayList<>();

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    List<Message> messages = new ArrayList<>();
}
