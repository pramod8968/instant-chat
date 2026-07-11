package com.pramodbhat.instantchat.service.impl;

import com.pramodbhat.instantchat.model.ChatSession;
import com.pramodbhat.instantchat.model.User;
import com.pramodbhat.instantchat.service.MatchingService;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class MatchingServiceImpl implements MatchingService {

    //[TO-DO]: Visit again to this list as it is not a thread safe
    private final List<User> waitingUsers = new ArrayList<>();
    private final Random random = new Random();

    @Override
    public Optional<ChatSession> findMatch(User user){
        //already waiting
        if(waitingUsers.contains(user)){
            return Optional.empty();
        }
        if(waitingUsers.isEmpty()){
            waitingUsers.add(user);
            return Optional.empty();
        }
        int randomIndex = random.nextInt(waitingUsers.size());
        User randomUser = waitingUsers.get(randomIndex);
        waitingUsers.remove(randomIndex);
        return Optional.of(createChatSession(user, randomUser));

    }

    private ChatSession createChatSession(User user, User randomUser) {
        return new ChatSession(UUID.randomUUID().toString(), user, randomUser);
    }
}
