package com.pramodbhat.instantchat.service;

import com.pramodbhat.instantchat.model.ChatSession;
import com.pramodbhat.instantchat.model.User;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public interface MatchingService {
    Optional<ChatSession> findMatch(User user);
}
