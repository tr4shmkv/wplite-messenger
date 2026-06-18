import { Client } from "@stomp/stompjs";

let stompClient = null;

export const connectWebSocket = (
    currentUserId,
    onMessageReceived,
    onPresenceChange,
    onStatusUpdate
) => {
    stompClient = new Client({
    connectHeaders: {
        userId:
            currentUserId.toString()
    },
    brokerURL: "ws://localhost:8080/ws",
        reconnectDelay: 5000,
        onConnect: () => {
                console.log(
                    "Connected as user:",
                    currentUserId
                );
                console.log(
                    "Subscribing to:",
                    `/topic/messages/${currentUserId}`
                );
            console.log(
                "WebSocket Connected"
            );
            stompClient.subscribe(
                `/topic/messages/${currentUserId}`,
                (message) => {
                    console.log(
                        "WebSocket received:",
                        message.body
                    );
                    const receivedMessage =
                        JSON.parse(message.body);
                console.log("Calling callback");
                onMessageReceived(
                    receivedMessage
                );
                console.log("Callback finished");
                }
            );
            stompClient.subscribe(
                `/topic/status/${currentUserId}`,
                (message) => {
                    const update =
                        JSON.parse(
                            message.body
                        );
                    onStatusUpdate(
                        update
                    );
                }
            );
            stompClient.subscribe(
                "/topic/presence",
                (message) => {
                    const presence =
                        JSON.parse(
                            message.body
                        );
                    onPresenceChange(
                        presence
                    );
                }
            );
            stompClient.subscribe(
            `/topic/status/${currentUserId}`,
            (message) => {
                console.log(
                    "STATUS UPDATE:",
                    message.body
                );
                const update =
                    JSON.parse(
                        message.body
                    );
                onStatusUpdate(
                    update
                );
            }
        );
        }
    });
    stompClient.activate();
};
export const disconnectWebSocket =
    () => {
        if (stompClient) {
            stompClient.deactivate();
        }
    };
export const sendWebSocketMessage =
    (message) => {
        if (stompClient?.connected) {
            stompClient.publish({
                destination: "/app/chat",
                body: JSON.stringify(message)
            });
        }
    };