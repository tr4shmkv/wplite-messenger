package com.sahil.wplite.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.sahil.wplite.dto.MessageRequest;
import com.sahil.wplite.dto.MessageResponse;
import com.sahil.wplite.dto.StatusUpdate;
import com.sahil.wplite.entity.Message;
import com.sahil.wplite.entity.MessageStatus;
import com.sahil.wplite.entity.User;
import com.sahil.wplite.repository.MessageRepository;
import com.sahil.wplite.repository.UserRepository;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final SimpMessagingTemplate messagingTemplate;
        public void markDelivered(
                Long messageId
        ) {
        Message message =
                messageRepository
                        .findById(
                                messageId
                        )
                        .orElseThrow();
        message.setStatus(
                MessageStatus.DELIVERED
        );
        messageRepository.save(
                message
        );
                messagingTemplate
                .convertAndSend(
                        "/topic/status/" +
                        message.getSender()
                                .getId(),
                        new StatusUpdate(
                                message.getId(),
                                MessageStatus.DELIVERED
                        )
                );
        }
        public void markRead(
        Long messageId
                ) {
                Message message =
                        messageRepository
                                .findById(
                                        messageId
                                )
                                .orElseThrow();
                message.setStatus(
                        MessageStatus.READ
                );
                messageRepository.save(
                        message
                );
                messagingTemplate
                .convertAndSend(
                        "/topic/status/" +
                        message.getSender()
                                .getId(),
                        new StatusUpdate(
                                message.getId(),
                                MessageStatus.READ
                        )
                );
                }
    public MessageService(
            MessageRepository messageRepository,
            UserRepository userRepository,
            SimpMessagingTemplate messagingTemplate
    ) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.messagingTemplate = messagingTemplate;
    }
    public MessageResponse sendMessage(
            MessageRequest request
    ) {
        User sender =
                userRepository
                        .findById(
                                request.getSenderId()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Sender not found"
                                ));
        User receiver =
                userRepository
                        .findById(
                                request.getReceiverId()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Receiver not found"
                                ));
        Message message =
                new Message();
        message.setSender(
                sender
        );
        message.setReceiver(
                receiver
        );
        message.setContent(
                request.getContent()
        );
        message.setMediaUrl(
                request.getMediaUrl()
        );
        message.setFileName(
                request.getFileName()
        );
        message.setType(
                request.getType()
        );
        message.setStatus(
                MessageStatus.SENT
        );
        message.setTimestamp(
                LocalDateTime.now()
        );
        Message savedMessage =
                messageRepository.save(
                        message
                );
                return new MessageResponse(
                sender.getId(),
                receiver.getId(),
                savedMessage.getId(),
                sender.getUsername(),
                receiver.getUsername(),
                savedMessage.getContent(),
                savedMessage.getMediaUrl(),
                savedMessage.getFileName(),
                savedMessage.getType(),
                savedMessage.getStatus(),
                savedMessage.getTimestamp()
                );

    }
    public List<MessageResponse>
    getChatHistory(
            Long senderId,
            Long receiverId
    ) {
        return messageRepository
                .findBySenderIdAndReceiverIdOrReceiverIdAndSenderIdOrderByTimestampAsc(
                        senderId,
                        receiverId,
                        senderId,
                        receiverId
                )
                .stream()
                .map(message ->
                new MessageResponse(
                        message.getSender().getId(),
                        message.getReceiver().getId(),
                        message.getId(),
                        message.getSender().getUsername(),
                        message.getReceiver().getUsername(),
                        message.getContent(),
                        message.getMediaUrl(),
                        message.getFileName(),
                        message.getType(),
                        message.getStatus(),
                        message.getTimestamp()
                )
                )
                .toList();
    }
}