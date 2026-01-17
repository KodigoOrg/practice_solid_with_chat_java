package org.kodigo.jd23.chat.model;

import org.kodigo.jd23.chat.datastructure.MessageDataStore;
import org.kodigo.jd23.chat.datastructure.MessageProcessor;

import java.util.ArrayList;
import java.util.List;

/* 5. Chat.java
 * Explicación:
 * - Representa una conversación.
 * - Usa una abstracción (MessageDataStore) para almacenar mensajes.
 * - Permite agregar participantes y enviar mensajes.
 *
 * ... next: (6). ChatService.java
 */
public class Chat {
    private final String id;
    private final List<User> participants;
    private final MessageDataStore messages;

    public Chat(String id, MessageDataStore messageStore) {
        this.id = id;
        this.participants = new ArrayList<>();
        this.messages = messageStore;
    }

    public void addParticipant(User user) {
        participants.add(user);
    }

    public void addMessage(Message message) {
        messages.add(message);
    }

    public void removeMessage(Message message) {
        messages.remove(message);
    }

    /*
     * 10.1 Paso 3: (3.1)Modificar Chat.java y (3.2)ChatService.java
     * Actualizamos el servicio para que reciba la orden de mostrar, pero delegando
     * el formato a la interfaz.
     *
     * ... next: (10.2) Paso 3: (3.2)ChatService.java
     */
    // (3.1)
    public void processAllMessages(MessageProcessor processor) {
        messages.forEachMessage(processor);
    }
}
