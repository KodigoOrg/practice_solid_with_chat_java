package org.kodigo.jd23.chat.service;

import org.kodigo.jd23.chat.model.User;

import java.util.HashMap;
import java.util.Map;

/* 7. UserService.java
 * Explicación:
 * - Se encarga de gestionar la creación y recuperación de usuarios.
 * - Aplica el principio de responsabilidad única (SRP).
 *
 * ... next: (8). <<interface>> MessageProcessor
 */
public class UserService {
    private final Map<String, User> users = new HashMap<>();

    public User createUser(String id, String name) {
        User user = new User(id, name);
        users.put(id, user);
        return user;
    }

    public User getUser(String id) {
        return users.get(id);
    }
}
