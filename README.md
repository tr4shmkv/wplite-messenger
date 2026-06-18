# WP Lite

WP Lite is a full-stack real-time messaging application inspired by WhatsApp, built using Spring Boot and React. The application allows users to create accounts, authenticate securely, exchange messages in real time, share images, track online presence, and receive live delivery and read receipts.

This project was built to gain hands-on experience developing real-time web applications, covering WebSocket communication, backend API development, database design, file uploads, and modern frontend user experiences.

---

## Features

### Authentication

* User registration
* User login
* Persistent user sessions using local storage
* Secure backend authentication flow

### Real-Time Messaging

* One-to-one private conversations
* Instant message delivery using WebSockets
* Persistent chat history
* Automatic message synchronization across clients
* Auto-scrolling chat window

### Message Status Tracking

* Sent status
* Delivered status
* Read status
* Real-time status updates without page refresh

### Online Presence

* Live online/offline indicators
* Real-time presence updates
* Automatic connection and disconnection tracking

### Media Sharing

* Image uploads
* Real-time image messaging
* Full-size image preview
* Server-side file storage

### User Experience

* Responsive chat interface
* Conversation sidebar
* Message timestamps
* Modern UI built with Tailwind CSS and shadcn/ui

---

## Tech Stack

### Backend

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring WebSocket
* STOMP Messaging
* Hibernate
* PostgreSQL
* Lombok

### Frontend

* React
* React Router
* Axios
* STOMP.js
* Tailwind CSS
* shadcn/ui

### Development Tools

* Maven
* Git
* GitHub
* VS Code

---

## Architecture

WP Lite follows a client-server architecture:

```text
Frontend (React)
        │
        ▼
REST APIs + WebSockets
     (Spring Boot)
        │
        ▼
PostgreSQL Database
```

The React frontend communicates with the Spring Boot backend through REST APIs and WebSockets. REST APIs handle authentication, user management, message history retrieval, and file uploads, while WebSockets enable real-time messaging, online presence updates, and delivery/read receipts.

---

## Database Design

### User

Stores user account information.

Fields:

* id
* username
* email
* password

### Message

Stores messages exchanged between users.

Fields:

* id
* sender
* receiver
* content
* mediaUrl
* fileName
* type
* status
* timestamp

### MessageType

Represents the type of message.

Values:

* TEXT
* IMAGE

### MessageStatus

Represents the lifecycle of a message.

Values:

* SENT
* DELIVERED
* READ

---

## API Endpoints

### Authentication

POST `/api/auth/register`

POST `/api/auth/login`

### Users

GET `/api/users`

GET `/api/online-users`

### Messages

POST `/api/messages`

GET `/api/messages/{senderId}/{receiverId}`

PUT `/api/messages/delivered/{messageId}`

PUT `/api/messages/read/{messageId}`

### Uploads

POST `/api/upload`

---

## WebSocket Endpoints

### Connection Endpoint

```text
/ws
```

### Client Destination

```text
/app/chat
```

### Message Topics

```text
/topic/messages/{userId}
```

### Presence Topic

```text
/topic/presence
```

### Status Topic

```text
/topic/status/{userId}
```

---

## Running the Project

### Clone the Repository

```bash
git clone <repository-url>
```

---

### Backend Setup

Navigate to the backend folder:

```bash
cd wplite-backend
```

Configure your database credentials inside:

```properties
application.properties
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

The backend will start on:

```text
http://localhost:8080
```

---

### Frontend Setup

Navigate to the frontend folder:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

The frontend will start on:

```text
http://localhost:5173
```

---

## Key Learnings

Through building WP Lite, I gained practical experience with:

* Developing RESTful APIs using Spring Boot
* Implementing real-time communication using WebSockets
* Using STOMP for bidirectional messaging
* Designing relational database models with JPA and Hibernate
* Managing message delivery and read receipts
* Implementing online user presence tracking
* Handling file uploads and media storage
* Building responsive user interfaces using React
* Managing frontend state and real-time updates
* Structuring and organizing a full-stack application

---

## Future Improvements

Potential enhancements for future versions:

* File sharing (PDFs, ZIPs, Documents)
* Voice messages
* Video sharing
* Typing indicators
* Unread message counters
* Group chats
* User profile pictures
* JWT authentication
* Cloud media storage (AWS S3 / Cloudinary)
* Push notifications
* Message reactions
* Message editing and deletion
* Deployment to Render and Vercel

---

## Author

Built by Sahil.
