# CLAUDE.md — App Chat Realtime

## Tổng quan dự án

Ứng dụng chat thời gian thực (real-time chat) xây dựng bằng **Spring Boot 3.2.5** với Java 17. Hỗ trợ chat 1-1 (DIRECT) và chat nhóm (GROUP), bao gồm các tính năng: gửi/sửa/xóa tin nhắn, reply tin nhắn, đính kèm file, quản lý phòng chat, thông báo, và theo dõi trạng thái đã đọc.

---

## Tech Stack

| Layer          | Công nghệ                      |
|----------------|--------------------------------|
| Framework      | Spring Boot 3.2.5              |
| Language       | Java 17                        |
| Build Tool     | Maven (Maven Wrapper included) |
| Database       | MySQL 8+                       |
| ORM            | Spring Data JPA / Hibernate    |
| Validation     | Spring Boot Starter Validation |
| Mapping        | MapStruct 1.6.3                |
| Boilerplate    | Lombok 1.18.32                 |
| Container      | Docker Compose (MySQL service) |

---

## Cách chạy dự án

### Yêu cầu
- Java 17+
- MySQL 8+ đang chạy trên `localhost:3306`
- Database `app_chat` đã được tạo

### Khởi động MySQL bằng Docker Compose
```bash
docker compose up -d
```

### Chạy ứng dụng
```bash
./mvnw spring-boot:run
```
Ứng dụng chạy tại: `http://localhost:8088`

### Build project
```bash
./mvnw clean package -DskipTests
```

### Chạy tests
```bash
./mvnw test
```

---

## Cấu trúc thư mục

```
src/main/java/com/app/appchatrealtime/
├── AppChatRealtimeApplication.java   # Entry point
├── config/                           # Cấu hình (CORS, WebSocket, Security, ...)
├── controller/                       # REST Controllers
├── dto/
│   ├── request/                      # Request DTOs (phân nhóm theo domain)
│   │   ├── authRequest/              # LoginRequest, RegisterRequest
│   │   ├── userRequest/              # UpdateUserRequest, ChangePasswordRequest
│   │   ├── roomRequest/              # CreateRoomRequest, UpdateRoomRequest
│   │   ├── messageRequest/           # SendMessageRequest, UpdateMessageRequest
│   │   ├── roomMemberRequest/
│   │   ├── messageReadRequest/
│   │   ├── notificationRequest/
│   │   └── attachmentRequest/
│   └── response/                     # Response DTOs
│       ├── ApiResponse.java          # Generic response wrapper
│       ├── PageResponse.java         # Paginated response wrapper
│       ├── UserResponse.java
│       ├── RoomResponse.java
│       ├── MessageResponse.java
│       ├── ReplyMessageResponse.java
│       ├── AttachmentResponse.java
│       ├── RoomMemberResponse.java
│       ├── MessageReadResponse.java
│       ├── NotificationResponse.java
│       └── AuthResponse.java
├── entity/                           # JPA Entities
│   ├── User.java
│   ├── Room.java
│   ├── RoomMember.java
│   ├── Message.java
│   ├── MessageRead.java
│   ├── Attachment.java
│   └── Notification.java
├── enums/
│   ├── UserStatus.java               # ONLINE, OFFLINE, BUSY, AWAY
│   ├── RoomType.java                 # DIRECT, GROUP
│   ├── MemberRole.java               # OWNER, ADMIN, MEMBER
│   ├── MessageType.java              # TEXT, IMAGE, FILE, SYSTEM, CALL
│   └── NotificationType.java         # NEW_MESSAGE, ROOM_INVITE, MEMBER_JOINED, MEMBER_LEFT, ROOM_RENAMED
├── exception/
│   ├── ErrorCode.java                # Enum chứa mã lỗi (chưa implement)
│   ├── AppException.java             # Custom exception (chưa implement)
│   └── GlobalExceptionHandler.java   # @ControllerAdvice (chưa implement)
├── mapper/                           # MapStruct mappers
│   ├── UserMapper.java
│   ├── RoomMapper.java
│   ├── RoomMemberMapper.java
│   ├── MessageMapper.java
│   ├── MessageReadMapper.java
│   ├── AttachmentMapper.java
│   └── NotificationMapper.java
├── repository/                       # Spring Data JPA Repositories
│   ├── UserRepository.java
│   ├── RoomRepository.java
│   ├── RoomMemberRepository.java
│   ├── MessageRepository.java
│   ├── MessageReadRepository.java     # ⚠️ Typo: thiếu chữ 'a' (Messg_e_)
│   ├── AttachmentRepository.java
│   └── NotificationRepository.java
├── service/                          # Business logic (chưa implement)
└── util/                             # Utility classes (chưa implement)
```

---

## Entity Relationships (ERD)

```
User (1) ──── (N) RoomMember (N) ──── (1) Room
User (1) ──── (N) Message
User (1) ──── (N) Notification
Room (1) ──── (N) Message
Room (1) ──── (N) RoomMember
Room (N) ──── (1) Message [lastMessage — preview]
Message (1) ──── (N) Attachment
Message (1) ──── (N) MessageRead
Message (1) ──── (N) Message [replyTo — self-referencing]
Notification (N) ──── (1) Room [nullable]
Notification (N) ──── (1) Message [nullable]
```

---

## Quy ước code (Coding Conventions)

### 1. Entity
- Dùng **Lombok**: `@Data`, `@Builder`, `@AllArgsConstructor`, `@NoArgsConstructor`, `@FieldDefaults(level = AccessLevel.PRIVATE)`
- Field access level mặc định là `PRIVATE` (thông qua `@FieldDefaults`)
- ID sử dụng `Long` với `@GeneratedValue(strategy = GenerationType.IDENTITY)`
- Timestamp: `@CreationTimestamp` cho `createdAt`, `@UpdateTimestamp` cho `updatedAt`
- Quan hệ `@ManyToOne` luôn dùng `FetchType.LAZY`
- Quan hệ `@OneToMany` luôn kèm `@ToString.Exclude` và `@EqualsAndHashCode.Exclude` để tránh circular reference
- Soft delete cho Message (`isDeleted` flag)
- Comment bằng tiếng Việt giải thích logic nghiệp vụ

### 2. DTO
- **Request DTOs** được phân nhóm vào sub-package theo domain (vd: `dto.request.userRequest`)
- **Response DTOs** nằm chung trong `dto.response`
- Dùng `@FieldDefaults(level = AccessLevel.PRIVATE)` cho tất cả DTO
- Validation dùng Jakarta Bean Validation annotations (`@NotBlank`, `@NotNull`, `@Size`, `@Email`)
- `ApiResponse<T>` là generic wrapper cho mọi API response với cấu trúc:
  ```json
  {
    "code": 200,
    "message": "Thành công",
    "data": { ... }
  }
  ```
- `PageResponse<T>` cho các response phân trang

### 3. Mapper
- Dùng **MapStruct** với `componentModel = "spring"`
- Mỗi entity có một mapper interface riêng
- Lombok + MapStruct binding qua `lombok-mapstruct-binding:0.2.0`

### 4. Repository
- Extend `JpaRepository<Entity, Long>`
- Đặt tên theo convention: `{Entity}Repository`

### 5. Exception Handling
- `ErrorCode` enum: chứa mã lỗi ứng dụng (cần implement)
- `AppException`: custom runtime exception (cần implement)
- `GlobalExceptionHandler`: xử lý exception tập trung bằng `@ControllerAdvice` (cần implement)

### 6. Naming Conventions
- Package: lowercase, không dấu (vd: `appchatrealtime`)
- Class: PascalCase (vd: `SendMessageRequest`)
- Field: camelCase (vd: `fullName`, `avatarUrl`)
- Database column: snake_case (vd: `full_name`, `avatar_url`)
- Database table: plural snake_case (vd: `users`, `room_members`)

---

## Cấu hình quan trọng

### application.yaml
- **Port**: 8088
- **Database**: MySQL tại `localhost:3306/app_chat` (user: `root`, password: `root`)
- **DDL**: `hibernate.ddl-auto: update` (tự động cập nhật schema)
- **Timezone**: `Asia/Ho_Chi_Minh`
- **SQL logging**: Bật (`show-sql: true`, `format_sql: true`)

### Cấu hình chưa kích hoạt (commented)
- File upload (multipart, max 200MB)
- JWT authentication (secret, expiration)
- File upload directory

---

## Trạng thái phát triển

### ✅ Đã hoàn thành
- Entity layer (7 entities với đầy đủ relationships)
- Enum definitions (5 enums)
- Repository layer (7 repositories)
- Request DTOs (8 domain groups)
- Response DTOs (11 response classes)
- MapStruct mapper interfaces (7 mappers — chưa có mapping methods)
- ApiResponse & PageResponse wrapper
- Database schema design với indexes tối ưu

### 🔲 Chưa implement
- Controller layer (chưa có controller nào)
- Service layer (chưa có service nào)
- Exception handling (ErrorCode, AppException, GlobalExceptionHandler — chỉ có skeleton)
- Mapper methods (các mapper interface còn trống)
- Config classes (CORS, WebSocket, Security)
- Utility classes
- WebSocket/Real-time messaging
- JWT Authentication & Authorization
- File upload/download

---

## Lưu ý khi phát triển

### Database
- Unique constraint trên `room_members (room_id, user_id)` — mỗi user chỉ join room 1 lần
- Unique constraint trên `message_reads (message_id, user_id)` — mỗi user chỉ đọc 1 lần/tin nhắn
- Index `idx_messages_room_created` tối ưu cho query lịch sử chat
- Index `idx_notifications_user_read` tối ưu cho query thông báo chưa đọc
- Index `idx_message_reads_user` tối ưu cho query theo user

### Performance
- Tất cả `@ManyToOne` đều dùng `LAZY` loading
- `@OneToMany` đều `LAZY` + exclude khỏi `toString`/`equals`/`hashCode`
- Dùng `lastReadAt` trong `RoomMember` để tính unread count hiệu quả

### Known Issues
- ⚠️ `MessgeReadRepository.java` có lỗi đánh vần (thiếu chữ `a`) — nên rename thành `MessageReadRepository`
- ⚠️ `pom.xml` có 2 block `maven-compiler-plugin` — nên gộp thành 1

---

## API Response Format

Mọi API đều trả về theo cấu trúc `ApiResponse<T>`:

```json
// Success
{
  "code": 200,
  "message": "Thành công",
  "data": { ... }
}

// Error
{
  "code": 404,
  "message": "Không tìm thấy người dùng",
  "data": null
}
```

Cho phân trang, dùng `PageResponse<T>`:
```json
{
  "code": 200,
  "message": "Thành công",
  "data": {
    "content": [...],
    "currentPage": 0,
    "totalPages": 5,
    "totalElements": 50,
    "pageSize": 10
  }
}
```
