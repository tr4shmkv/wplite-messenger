package com.sahil.wplite.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sahil.wplite.entity.Message;

public interface MessageRepository
        extends JpaRepository<Message, Long> {
    List<Message>
    findBySenderIdAndReceiverIdOrReceiverIdAndSenderIdOrderByTimestampAsc(
            Long senderId,
            Long receiverId,
            Long receiverIdAgain,
            Long senderIdAgain
    );
}