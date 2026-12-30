package com.example.chatbot.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
private final ChatClient chatClient;
private final ChatMemory chatMemory;

public ChatService(ChatClient.Builder chatClientBuilder, ChatMemory chatMemory) {
    this.chatClient = chatClientBuilder.build();
    this.chatMemory = chatMemory;
}

public String chat(String conversationId, String userMessage) {
    //Récupérer l'historique de la conversation
    var memory= chatMemory.get(conversationId);

    // Ajouter le nouveau message de l'utilisateur à la mémoire de chat
    chatMemory.add(conversationId, new UserMessage(userMessage));
    System.out.println("Message reçu : " + userMessage);
    // Construire la requete avec l'historique complet
    String response = chatClient.prompt()
            .messages(memory)
            .call()
            .content();
     System.out.println("Réponse Ollama : " + response);
    
    chatMemory.add(conversationId, new AssistantMessage(response));
    return response;

}


}
