package com.app.appchatrealtime.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "attachments")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Attachment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "message_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Message message;

    // URL trỏ tới file (lưu local hoặc cloud)
    @Column(name = "file_url", nullable = false, length = 500)
    String fileUrl;

    // Tên file gốc để hiển thị cho người dùng
    @Column(name = "file_name", nullable = false, length = 255)
    String fileName;

    // MIME type: image/jpeg, application/pdf, ...
    @Column(name = "file_type", length = 100)
    String fileType;

    // Kích thước file tính bằng bytes
    @Column(name = "file_size")
    Long fileSize;

    // Chỉ có giá trị khi file là ảnh
    @Column(name = "thumbnail_url", length = 500)
    String thumbnailUrl;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    LocalDateTime createdAt;
}
