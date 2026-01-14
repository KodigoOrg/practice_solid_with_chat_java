package org.kodigo.jd23.chat.service;

import org.kodigo.jd23.chat.model.Chat;
import org.kodigo.jd23.chat.model.Message;
import org.kodigo.jd23.chat.model.User;

import java.util.HashMap;
import java.util.Map;

/* 6. ChatService.java
 * Explicación:
 * - Maneja la lógica del sistema de chats (crear, enviar mensajes, ver historial).
 * - SRP aplicado: se encarga exclusivamente de los chats.
 *
 * ... next: (7). UserService.java
 */
public class ChatService {
    private final Map<String, Chat> chats = new HashMap<>();

    public Chat createChat(String id) {
        Chat chat = new Chat(id);
        chats.put(id, chat);
        return chat;
    }

    public void sendMessage(String chatId, User user, String content) {
        Chat chat = chats.get(chatId);
        if (chat != null) {
            chat.addMessage(new Message(user, content));
        } else {
            System.out.println("Chat no encontrado.");
        }
    }

    /*
    public void getMessage(String chatId) {
        Chat chat = chats.get(chatId);
        if (chat != null) {
            chat.getMessages();
        } else {
            System.out.println("Chat no encontrado.");
        }
    }
     */
    /* 10.2 Paso 3: (3.1)Modificar Chat.java y (3.2)ChatService.java
     * Actualizamos el servicio para que reciba la orden de mostrar, pero delegando el formato a la interfaz.
     *
     * ... next: (11). Main.java
     */
    // (3.2)
    public void printChatHistory(String chatId) {
        Chat chat = chats.get(chatId);
        if (chat != null) {
            // Usamos una Lambda para definir CÓMO se imprime sin ensuciar la lógica
            chat.processAllMessages(m -> {
                System.out.printf("[%s] %s: %s%n",
                        m.getTimestamp().withNano(0), // Limpiamos decimales de tiempo
                        m.getSender().getName(),
                        m.getContent());
            });
        } else {
            System.err.println("Error: Chat no encontrado.");
        }
    }
}
