package com.puj.server;

import com.puj.services.ServicioBiblioteca;
import com.puj.services.ServicioBibliotecaImpl;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class server {
    public static void main(String[] args) throws Exception {
        // Set RMI server hostname explicitly
        String hostProp = System.getProperty("java.rmi.server.hostname", "10.30.75.8");
        System.setProperty("java.rmi.server.hostname", hostProp);

        String dbUrl  = System.getProperty("DB_URL",  "jdbc:postgresql://localhost:5432/library");
        String dbUser = System.getProperty("DB_USER", "postgres");
        String dbPass = System.getProperty("DB_PASS", "postgres");
        int port      = Integer.parseInt(System.getProperty("RMI_PORT", "1099"));
        String bind   = System.getProperty("BIND_NAME", "LibraryService");

        // Levantar Registry embebido
        Registry registry = LocateRegistry.createRegistry(port);

        // Crear e instalar el servicio (ya está exportado por extender UnicastRemoteObject)
        ServicioBiblioteca service = new ServicioBibliotecaImpl(dbUrl, dbUser, dbPass);
        registry.rebind(bind, service);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("[" + dtf.format(LocalDateTime.now()) + "] Servidor RMI iniciado en " + hostProp + ":" + port + " (" + bind + ")");
    }
}
