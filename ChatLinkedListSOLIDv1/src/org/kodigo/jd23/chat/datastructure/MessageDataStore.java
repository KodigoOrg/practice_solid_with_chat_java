package org.kodigo.jd23.chat.datastructure;

import org.kodigo.jd23.chat.model.Message;

public interface MessageDataStore {
    void add(Message message);
    void remove(Message message);
    void forEachMessage(MessageProcessor processor);
    boolean isEmpty();
}
