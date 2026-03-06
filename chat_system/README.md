# Multi-User Chat System

##  Business Analysis

### Problem Statement
Traditional communication platforms require heavy infrastructure. This system provides a **lightweight, self-contained solution** for real-time group communication with minimal overhead, making it ideal for:
- **Internal enterprise communication** within organizations
- **Educational platforms** for real-time student collaboration
- **Gaming servers** requiring chat functionality
- **IoT applications** needing reliable message routing

### Key Business Values
- **Scalability**: Multi-threaded architecture handles hundreds of concurrent users
- **Reliability**: Message persistence ensures no data loss
- **Cost-Effective**: Minimal resource consumption with Java's efficient runtime
- **User Retention**: Real-time notifications keep users engaged
- **Security**: User authentication and private messaging capabilities

### Use Cases
1. **Team Collaboration** - Multiple teams (rooms) communicate independently without interference
2. **User Engagement** - Real-time messages improve user experience and interaction
3. **Data Persistence** - Historical logs support audit trails and compliance
4. **Scalable Growth** - Architecture supports adding additional features without major refactoring

---

## Architecture & Design

The system employs a **multi-tier client-server architecture** with clear separation between presentation, logic, and data layers. Each component is designed to handle concurrent operations efficiently while maintaining data integrity.

### Design Patterns

**Multi-threading Pattern** enables each client connection to run on a dedicated thread for non-blocking I/O, preventing server bottlenecks and allowing hundreds of simultaneous connections.

**MVC Architecture** separates user interface (FXML views) from business logic (Controllers), ensuring clean code organization and maintainability.

**Singleton Pattern** centralizes resource management through RoomManager and FileStorageService, guaranteeing single instances coordinate all room and file operations.

**Observer Pattern** powers real-time UI updates using JavaFX Platform.runLater(), allowing message handlers to safely update the GUI from background threads.

**Factory Pattern** manages Room and Client object creation through RoomManager, encapsulating instantiation logic.

### Core Components

**ChatServer** runs the main listening socket on port 12345, accepting incoming client connections and spawning a new ClientHandler thread for each client. It orchestrates the room management system and routes all network traffic.

**ClientHandler** processes all incoming client requests including room joins, message sends, and private messages. It authenticates users with username validation, manages the client lifecycle from connection to disconnection, and handles all protocol-level communication.

**RoomManager** maintains the active collection of chat rooms and provides dynamic room creation on-demand. It manages the associations between clients and rooms, handles message broadcasting to room subscribers, and persists room metadata.

**FileStorageService** provides persistent storage for all system data—rooms, users, and messages—using synchronized methods to prevent data corruption in a multi-threaded environment. All activity is automatically logged for audit trails and compliance.

**JavaFX GUI Client** delivers a professional user interface with login authentication, real-time message display with auto-scrolling, seamless room switching, private messaging capabilities, and responsive FXML-based theming.

---

## Technologies & Stack

**Java 23** provides the foundation with object-oriented design, concurrent collections, and modern language features for safe multi-threaded programming.

**JavaFX 17.0.6** delivers a modern GUI framework with FXML support, enabling professional user interfaces with embedded web components and responsive controls.

**Maven 3.13.0+** automates the build process, manages dependencies, and packages the application with standardized project organization.

**JUnit 5.10.2** enables comprehensive unit testing for code validation and quality assurance.

The implementation leverages advanced Java features including **Java NIO** for efficient non-blocking socket communication, **ConcurrentHashMap** for thread-safe data structures, **Data Streams** for efficient binary message serialization, **Platform.runLater()** for safe JavaFX UI updates from background threads, and **FXML** for clean separation between UI markup and application logic.

---

## Key Features

### Implemented Features
- **Multi-Room Chat**: Create and join unlimited chat rooms
- **Real-Time Messaging**: Instant message delivery with UTF-8 support
- **User Authentication**: Username-based client identification
- **Message Persistence**: All messages logged to `messages.txt` with timestamp and room metadata
- **User Registry**: Maintains list of all registered users in `users.txt`
- **Room Management**: Dynamic room creation and persistence in `rooms.txt`
- **Private Messaging**: Direct user-to-user communication
- **Graceful Disconnection**: Automatic cleanup of disconnected clients
- **Concurrent Connection Handling**: Support for multiple simultaneous users

### Protocol Features
- **Command-Based Protocol**: 
  - `/join <roomname>` - Switch to chat room
  - `/pm <username> <message>` - Send private message
  - Message routing with sender information

---

## Getting Started

### Prerequisites
- **Java Development Kit (JDK)** 23 or higher
- **Maven** 3.6.0 or higher
- Windows, macOS, or Linux

### Installation & Build

```bash
# Navigate to project directory
cd chat_system

# Build with Maven
mvn clean package

# Run the server
java -cp target/classes com.example.chat_system.ChatServer

# Run the client (in separate terminal)
java -cp target/classes:$JAVAFXPATH --module-path $JAVAFXPATH --add-modules javafx.controls,javafx.fxml com.example.chat_system.HelloApplication
```

### First Run
1. **Start ChatServer** - Listens on `localhost:12345`
2. **Launch Client** - Enter username on login screen
3. **Create/Join Room** - Type room name and start chatting
4. **View Messages** - Real-time display in message list
5. **Data Persistence** - Check `rooms.txt`, `users.txt`, `messages.txt`

---

## Security Considerations

### Current Implementation
- Basic username authentication
- Client identity verification
- Protected file I/O with exception handling
- Thread-safe data structures

### Production Enhancements (Roadmap)
-  Implement encryption (TLS/SSL)
-  Add user password hashing with bcrypt
-  Role-based access control (admin, moderator, user)
-  Message encryption at rest
-  Input validation and sanitization

---

## Future Enhancements

### Phase 2: Enterprise Features
- [ ] **Database Integration**: Replace flat files with PostgreSQL/MySQL
- [ ] **Encryption**: End-to-end message encryption
- [ ] **User Profiles**: Avatar, status, preferences
- [ ] **Message History**: Retrieve past conversations
- [ ] **Admin Dashboard**: User management and moderation tools

### Phase 3: Advanced Features
- [ ] **File Sharing**: Send documents through chat
- [ ] **Rich Text Messages**: Support formatting and emojis
- [ ] **User Search**: Find and connect with other users
- [ ] **Notifications**: Desktop alerts for new messages
- [ ] **REST API**: Enable third-party integrations

### Phase 4: Scalability & DevOps
- [ ] **Microservices Architecture**: Separate services for authentication, messaging
- [ ] **Load Balancing**: Handle millions of concurrent users
- [ ] **Docker Containerization**: Easy deployment
- [ ] **Cloud Deployment**: AWS/Azure integration
- [ ] **Kubernetes Orchestration**: Auto-scaling and high availability

---
