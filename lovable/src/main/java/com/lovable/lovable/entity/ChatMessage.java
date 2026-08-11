package com.lovable.lovable.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@FieldDefaults(level = AccessLevel.PRIVATE )
@Getter
@Setter
public class ChatMessage {
    Long id;
    Project project;
    User user;
    String context;
    String toolCalls;
    String toolCallId;
    Integer tokenUsed;
    Instant createdAt;
    ChatMessageRole Role;
}
