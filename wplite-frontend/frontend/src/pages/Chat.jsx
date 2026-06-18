import {
    connectWebSocket,
    disconnectWebSocket,
    sendWebSocketMessage
}
from "@/services/websocket";
import { Avatar, AvatarFallback } from "@/components/ui/avatar";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Separator } from "@/components/ui/separator";
import { useEffect, useRef, useState } from "react";
import api from "@/services/api";

export default function Chat() {
    const fileInputRef =
    useRef(null);
    const [onlineUsers,
       setOnlineUsers] =
       useState([]);
    const messagesEndRef =
    useRef(null);
    const [selectedUser, setSelectedUser] =
    useState(null);
    const [messages, setMessages] = useState([]);
    const [messageText, setMessageText] = useState("");
    const [users, setUsers] = useState([]);
    const selectedUserRef =
    useRef(null);
    useEffect(() => {
        selectedUserRef.current =
            selectedUser;
    }, [selectedUser]);
    console.log(
    "Online Users:",
    onlineUsers
    );
    const currentUser = JSON.parse(
    localStorage.getItem("user")
  );
  const fetchOnlineUsers =
    async () => {
        const response =
            await api.get(
                "/api/online-users"
            );
        setOnlineUsers(
            response.data
        );
    };
    useEffect(() => {
    fetchOnlineUsers();
    }, []);
  useEffect(() => {
        messagesEndRef.current
            ?.scrollIntoView({
                behavior: "smooth"
            });
    }, [messages]);
    useEffect(() => {
        connectWebSocket(
            currentUser.userId,
            async (message) => {
                console.log(
                    "Received message:",
                    message
                );
                const openConversation =
                    selectedUserRef.current;
                if (
                    openConversation &&
                    (
                        Number(message.senderId) ===
                        Number(openConversation.userId)
                        ||
                        Number(message.receiverId) ===
                        Number(openConversation.userId)
                    )
                ) {
                    setMessages(
                        prev => [
                            ...prev,
                            message
                        ]
                    );
                    console.log(
                    "Open conversation:",
                    openConversation
                );
                console.log(
                    "Message sender:",
                    message.senderId
                );
                console.log(
                    "Message receiver:",
                    message.receiverId
                );
                console.log(
                    "Current user:",
                    currentUser.userId
                );
                    if (
                    openConversation &&
                    Number(message.senderId) ===
                    Number(openConversation.userId) &&
                    Number(message.receiverId) ===
                    Number(currentUser.userId)
                ) {
                    try {
                    console.log(
                        "MARKING READ",
                        message.id
                    );
                    console.log("BEFORE READ PUT");
                        await api.put(
                            `/api/messages/read/${message.id}`
                        );
                    console.log("AFTER READ PUT");
                    } catch (error) {
                        console.error(error);
                    }
                }
                }
                if (
                    Number(message.receiverId) ===
                    Number(currentUser.userId)
                ) {
                    try {
                        await api.put(
                            `/api/messages/delivered/${message.id}`
                        );
                    } catch (error) {
                        console.error(error);
                    }
                }
            },
            (presence) => {
                if (presence.online) {
                    setOnlineUsers(
                        prev => [
                            ...new Set([
                                ...prev,
                                presence.userId
                            ])
                        ]
                    );
                } else {
                    setOnlineUsers(
                        prev =>
                            prev.filter(
                                id =>
                                    id !==
                                    presence.userId
                            )
                    );
                }
            },
        (update) => {
            console.log(
                "STATUS CALLBACK:",
                update
            );
            setMessages(
                prev =>
                    prev.map(
                        message => {
                            if (
                                message.id !==
                                update.messageId
                            ) {
                                return message;
                            }
                            if (
                                message.status ===
                                "READ"
                            ) {
                                return message;
                            }

                            return {
                                ...message,
                                status:
                                    update.status
                            };

                        }
                    )
            );
        }
        );
        return () => {
            disconnectWebSocket();
        };
    }, []);
  useEffect(() => {
  fetchUsers();
    }, []);
    const fetchUsers = async () => {
    try {
        const response =
        await api.get("/api/users");
        console.log("Current User:", currentUser);
        console.log("API Response:", response.data);
        const filteredUsers =
            response.data.filter(
                user =>
                    user.userId !== currentUser.userId
            );
        console.log("Filtered Users:", filteredUsers);
        setUsers(filteredUsers);
        setUsers(
        response.data.filter(
            user =>
            user.userId !==
            currentUser.userId
        )
        );
    } catch (error) {
        console.error(error);
    }
    };
        const fetchMessages = async (
            otherUser
        ) => {
            try {
                const response =
                    await api.get(
                        `/api/messages/${currentUser.userId}/${otherUser.userId}`
                    );
                setMessages(
                    response.data
                );
                response.data
                    .filter(
                        message =>
                            Number(
                                message.receiverId
                            ) ===
                            Number(
                                currentUser.userId
                            )
                    )
                    .filter(
                        message =>
                            message.status ===
                            "DELIVERED"
                    )
                    .forEach(
                        async message => {
                            await api.put(
                                `/api/messages/read/${message.id}`
                            );
                        }
                    );
            } catch (error) {
                console.error(
                    error
                );
            }
        };
        const handleFileUpload =
            async (event) => {
                const file =
                    event.target.files[0];
                if (!file) {
                    return;
                }
                try {
                    const formData =
                        new FormData();
                    formData.append(
                        "file",
                        file
                    );
                const response =
                    await api.post(
                        "/api/upload",
                        formData,
                        {
                            headers: {
                                "Content-Type":
                                    "multipart/form-data"
                            }
                        }
                    );
                sendWebSocketMessage({
                    senderId:
                        currentUser.userId,
                    receiverId:
                        selectedUser.userId,
                    content: "",
                    mediaUrl:
                        response.data,
                    fileName:
                        file.name,
                    type: "IMAGE"
                });
                } catch (error) {
                    console.error(
                        error
                    );
                }
            };
    const sendMessage = () => {
        if (!selectedUser) return;
        if (!messageText.trim()) return;
        sendWebSocketMessage({
            senderId:
                currentUser.userId,
            receiverId:
                selectedUser.userId,
            content:
                messageText,
            mediaUrl: null,
            fileName: null,
            type: "TEXT"
        });
        setMessageText("");
    };
  return (
    <div className="h-screen flex bg-background">
      <div className="w-72 border-r">
        <div className="p-4">
          <h1 className="text-2xl font-black">
            WP <span className="text-primary">/</span> Lite
          </h1>
        </div>
        <Separator />
        <div className="p-4">
          <div className="flex items-center gap-3">
            <Avatar>
              <AvatarFallback>
                {currentUser.username[0].toUpperCase()}
              </AvatarFallback>
            </Avatar>
            <div>
              <p className="font-medium">
                {currentUser.username}
              </p>
              <p className="text-xs text-muted-foreground">
                Online
              </p>
            </div>
          </div>
        </div>
        <Separator />
        <div className="p-4">
          <h2 className="text-sm text-muted-foreground mb-3">
            Conversations
          </h2>
          <div className="space-y-2">
            {
            users.map(user => (
            <Button
                key={user.userId}
                variant="ghost"
                className="w-full justify-start"
                onClick={() => {setSelectedUser(user);
                                fetchMessages(user);}
                }
            >
                {user.username}
                <p
                className="
                text-xs
                text-muted-foreground"
                >
                {
                    onlineUsers.includes(
                        user.userId
                    )
                        ? "🟢 Online"
                        : "⚫ Offline"
                }
                </p>
                </Button>
            ))
            }
          </div>
        </div>
      </div>
      <div className="flex flex-col flex-1">
        <div className="h-16 border-b flex items-center px-6">
        <h2 className="font-semibold">
            {
                selectedUser
                    ? selectedUser.username
                    : "Select a conversation"
            }
        </h2>
        </div>
        <div className="flex-1 p-6 space-y-4 overflow-y-auto">
        <p className="text-xs">
        Messages: {messages.length}
        </p>
        {
            messages.map(message => {
                const isMine =
                    message.senderUsername === currentUser.username;
                return (
            <div
                key={message.id}
                className={
                    isMine
                        ? "flex flex-col items-end"
                        : "flex flex-col items-start"
                }
            >
                <div
                    className={
                        isMine
                            ? "max-w-xs rounded-xl bg-primary text-primary-foreground p-3"
                            : "max-w-xs rounded-xl border p-3"
                    }
                >
                    {
                    message.type ===
                    "IMAGE"
                        ? (
                            <img
                                src={
                                    `http://localhost:8080${message.mediaUrl}`
                                }
                                alt={message.fileName}
                                className="
                                    max-w-xs
                                    rounded-lg
                                    cursor-pointer
                                "
                                onClick={() =>
                                window.open(
                                    `http://localhost:8080${message.mediaUrl}`,
                                    "_blank"
                                )
                            }
                            />
                        )
                        : (
                            message.content
                        )
                }
                </div>
                <div
                    className="
                    flex
                    gap-2
                    mt-1
                    text-xs
                    text-muted-foreground
                    "
                >
                    <span>
                        {
                            new Date(
                                message.timestamp
                            ).toLocaleTimeString(
                                [],
                                {
                                    hour: "2-digit",
                                    minute: "2-digit"
                                }
                            )
                        }
                    </span>
                    {
                        isMine && (
                            <span>
                                {message.status}
                            </span>
                        )
                    }
                </div>
            </div>
                );
            })
        }
        <div
        ref={messagesEndRef}
        />
        </div>
        <div className="border-t p-4 flex gap-3">
            <input
                type="file"
                ref={fileInputRef}
                className="hidden"
                onChange={handleFileUpload}
            />
            <Button
                variant="outline"
                size="icon"
                onClick={() =>
                    fileInputRef.current?.click()
                }
            >
                +
            </Button>
            <Input
                placeholder="Type a message..."
                value={messageText}
                onChange={(e) =>
                    setMessageText(
                        e.target.value
                    )
                }
                onKeyDown={(e) => {
                    if (e.key === "Enter") {
                        sendMessage();
                    }
                }}
            />
            <Button
                onClick={sendMessage}
            >
                Send
            </Button>
        </div>
        </div>
      </div>
  );
}