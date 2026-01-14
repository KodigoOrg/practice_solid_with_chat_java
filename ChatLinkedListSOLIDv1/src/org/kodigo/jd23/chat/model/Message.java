package org.kodigo.jd23.chat.model;

import java.time.LocalDateTime;

/* 2. Message.java
 * Explicación:
 * - Representa un mensaje enviado por un usuario.
 * - Se registra automáticamente la hora de envío con LocalDateTime.now().
 *
 * ... next: (3). MessageNode.java
 */
public class Message {
    private final User sender;
    private final String content;
    private final LocalDateTime timestamp;

    public Message(User sender, String content) {
        this.sender = sender;
        this.content = content;
        this.timestamp = LocalDateTime.now(); // Marca el momento del envío
    }

    public User getSender() {
        return sender;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
