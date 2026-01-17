package org.kodigo.jd23.chat.application;

import org.kodigo.jd23.chat.model.User;
import org.kodigo.jd23.chat.service.ChatService;
import org.kodigo.jd23.chat.service.UserService;

import org.kodigo.jd23.chat.datastructure.MessageLinkedList;
import org.kodigo.jd23.chat.model.Message;

//11. Probemos nuestro sistema
public class Main {
    public static void main(String[] args) {
        // 1. Inicialización de Servicios (GRASP: Expert)
        // INYECCIÓN DE DEPENDENCIAS: Ahora decidimos aquí qué implementación de
        // almacenamiento usar (DIP)
        UserService userService = new UserService();
        ChatService chatService = new ChatService(MessageLinkedList::new);

        // 2. Creación de Usuarios
        User alice = userService.createUser("1", "Alice");
        User bob = userService.createUser("2", "Bob");

        // 3. Configuración del Chat
        String chatId = "CHAT-001";
        chatService.createChat(chatId);

        // 4. Simulación de Mensajes
        chatService.sendMessage(chatId, alice, "¡Hola Bob! ¿Cómo va el proyecto de Java?");
        esperar(500); // Pausa estética para el timestamp
        Message msgBorrar = chatService.sendMessage(chatId, bob, "Este mensaje será eliminado (Oops).");
        esperar(500);
        chatService.sendMessage(chatId, bob, "Va muy bien, aplicando SOLID y Listas Enlazadas.");
        esperar(500);
        chatService.sendMessage(chatId, alice, "¡Excelente! No olvides evitar el acoplamiento rígido.");

        // 4.1 Simulación de Eliminación
        System.out.println("--- Eliminando mensaje erróneo ---");
        chatService.removeMessage(chatId, msgBorrar);

        // 5. Mostrar Historial
        System.out.println("=== SISTEMA DE CHAT-LINKED_LIST_SOLID, V.BETA (Con DIP) ===");
        chatService.printChatHistory(chatId);
        System.out.println("===================================================");
    }

    private static void esperar(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
