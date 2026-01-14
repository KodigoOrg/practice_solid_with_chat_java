package org.kodigo.jd23.chat.model;

/* 1. User.java
 * Explicación:
 * - Representa a un usuario del sistema.
 * - Encapsula dos atributos: id (único) y nombre.
 * - Utiliza el principio de encapsulamiento, exponiendo los datos mediante getters.
 *
 * ... next: (2). Message.java
 */
public class User {
    private final String id;
    private final String name;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
