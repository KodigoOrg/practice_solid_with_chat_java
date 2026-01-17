package org.kodigo.jd23.chat.datastructure;

import org.kodigo.jd23.chat.model.Message;

/* 4. MessageLinkedList.java
 * Explicación:
 * - Lista enlazada personalizada que agrega mensajes al final (orden cronológico).
 * - Utiliza nodos NodoMensaje para almacenar los mensajes.
 * //- Permite imprimir los mensajes recorriendo la lista.
 *
 * Principio aplicado:
 * - SRP (Single Responsibility Principle): esta clase sólo se encarga del almacenamiento de los mensajes.
 *
 * ... next: (5). Chat.java
 */
public class MessageLinkedList implements MessageDataStore {
    private MessageNode head;

    @Override
    public void add(Message message) {
        MessageNode newMessageNode = new MessageNode(message);

        if (head != null) {
            MessageNode current = head;

            while (current.next != null) {
                current = current.next;
            }
            current.next = newMessageNode;
        } else {
            head = newMessageNode;
        }
    }

    @Override
    public void remove(Message message) {
        if (head == null) return;

        if (head.message.equals(message)) {
            head = head.next;
            return;
        }

        MessageNode current = head;
        while (current.next != null) {
            if (current.next.message.equals(message)) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }

    /* 9. Paso 2: Modificar MessageLinkedList.java
     * Añadimos un método que recorra la lista y ejecute el procesador. Esto mantiene ...
     * ... la responsabilidad de "recorrer" en la lista, pero la de "mostrar" fuera de ella.
     *
     * ... next: (10.1) Paso 3: (3.1)Modificar Chat.java
     */
    @Override
    public void forEachMessage(MessageProcessor processor) {
        MessageNode current = head;
        while (current != null) {
            processor.process(current.message);
            current = current.next;
        }
    }
}
