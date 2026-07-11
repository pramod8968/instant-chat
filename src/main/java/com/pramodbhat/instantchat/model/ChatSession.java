package com.pramodbhat.instantchat.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatSession {

    private String id;

    private User participantOne;

    private User participantTwo;
}
