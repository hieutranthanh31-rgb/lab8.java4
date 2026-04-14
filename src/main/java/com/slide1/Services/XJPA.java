package com.slide1.Services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class XJPA {
    private static EntityManagerFactory factory;

    static {
        // Tên "polyoe" phải khớp 100% với persistence-unit trong file persistence.xml
        factory = Persistence.createEntityManagerFactory("polyoe");
    }

    public static EntityManager getEntityManager() {
        // Trả về một EntityManager mới để tránh xung đột giữa các Servlet
        return factory.createEntityManager();
    }

    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}