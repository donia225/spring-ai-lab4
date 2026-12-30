package com.example.chatbot.dto;

import jakarta.validation.constraints.NotBlank;

public class ChatRequest {

@NotBlank(message = "L'identifiant de conversation est obligatoire.")
private String conversationId;

@NotBlank(message = "Le message ne peut pas être vide.")
private String message;

public ChatRequest() {}

public ChatRequest(String conversationId, String message) {
    this.conversationId = conversationId;
    this.message = message;}

public String getConversationId() {
     return conversationId;}

public String getMessage() {
            return message;
}

public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
}

public void setMessage(String message) {
        this.message = message;
}







}
