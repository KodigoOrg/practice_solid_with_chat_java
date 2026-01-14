package org.kodigo.jd23.chat.datastructure;

import org.kodigo.jd23.chat.model.Message;

/* 8. <<interface>> MessageProcessor, Paso 1: Crear una Interfaz Funcional (Behavior)
 * Esta interfaz define qué queremos hacer con cada mensaje.
 *
 * ... next: (9). Paso 2: Modificar MessageLinkedList.java
 */
public interface MessageProcessor {
    void process(Message message);
}
