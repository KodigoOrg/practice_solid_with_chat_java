package org.kodigo.jd23.chat.datastructure;

import org.kodigo.jd23.chat.model.Message;

/* 3. MessageNode.java
 * Explicación:
 * - Nodo individual de la lista enlazada.
 * - Contiene un objeto Mensaje y una referencia al siguiente nodo.
 *
 * ... next: (4). MessageLinkedList.java
 */
public class MessageNode {
    Message message;
    MessageNode next;

    public MessageNode(Message message) {
        this.message = message;
        next = null;
    }
}
