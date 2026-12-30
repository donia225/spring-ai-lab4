# SPRING AI - Lab 4 : Chatbot avec mémoire conversationnelle dans Spring AI

## 1 - Objectif du projet

Dans ce quatrième lab, nous allons construire un chatbot intelligent capable de se souvenir des conversations précédentes. L'objectif principal est de comprendre comment la mémoire conversationnelle transforme une simple interaction en une expérience fluide et contextuelle.

Le but est aussi de comprendre le concept de `ChatMemory` dans Spring AI, de savoir configurer et utiliser un identifiant de conversation unique et d'intégrer la mémoire avec le `ChatClient` pour enrichir les requêtes.

Enfin, nous allons apprendre à gérer la persistance et la limitation des messages mémorisés, ainsi qu'à tester l'indépendance de plusieurs conversations simultanées.

## 2 - Technologies utilisées

- Java
- Spring Boot
- Spring AI (ChatClient et ChatMemory)
- Ollama (modèle Qwen 2.5 3B)
- Maven
- Postman

## 3 - Fonctionnalités réalisées

### Création du DTO pour la requéte

J'ai créé une classe `ChatRequest` pour servir de Data Transfer Object (DTO), qui encapsule les informations nécessaires pour identifier la conversation et le message à traiter.
**@NotBlank** : pour garantir que les champs sont obligatoires.
**conversationId** : définit une clé unique pour la conversation.
**message** : texte saisi par l'utilisateur.

### Configuration de la mémoire conversationnelle

J'ai créé une classe de configuration `ChatMemoryConfig` pour déclarer le `ChatMemory`, qui est responsable du stockage des messages précédents. Spring AI offre une implémentation en mémoire (`MessageWindowChatMemory`).

**maxMessages** : permet de limiter le nombre de messages conservés pour éviter une surcharge de la fenêtre de contexte du LLM.

### Implémentation du service ChatService

J'ai créé une classe de service `ChatService` qui représente la logique métier de notre application.

**Détail du flux de données :**

1. **Récupération :** `chatMemory.get(conversationId)` retourne la liste des messages mémorisés pour cette conversation.
2. **Ajout utilisateur :** Le nouveau message de l'utilisateur est ajouté à la mémoire avant l'appel au LLM.
3. **Appel au LLM :** Le `ChatClient` envoie l'historique des messages au LLM pour générer une réponse.
4. **Ajout assistant :** La réponse générée est stockée dans la mémoire pour les prochaines interactions.

### Création du contrôleur REST

J'ai créé un contrôleur `ChatController` pour exposer notre API `/api/chat`. Il reçoit un `ChatRequest` contenant l'identifiant de la conversation et le message de l'utilisateur, puis appelle le service `ChatService` pour traiter le message et renvoyer la réponse du chatbot au format JSON.

### Gestion des erreurs

J'ai créé une classe GlobalExceptionHandler qui permet de gérer les erreurs de validation à l'aide de l'annotation `@ControllerAdvice`.

### Test l'API avec Postman
<img width="1436" height="892" alt="test-postman-chatbot1" src="https://github.com/user-attachments/assets/ed15cfd6-a790-4202-8c87-14361f3dffad" />

<img width="1335" height="848" alt="test-postman-chatbot2" src="https://github.com/user-attachments/assets/d09f2939-c8ea-420c-887f-2f147d492a58" />

















