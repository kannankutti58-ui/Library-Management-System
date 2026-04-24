package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryApplication {
    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("📚 LIBRARY MANAGEMENT SYSTEM STARTED!");
        System.out.println("========================================");
        System.out.println("🌐 Web Interface: http://localhost:8080");
        System.out.println("📖 API Base: http://localhost:8080/api");
        System.out.println("🗄️  H2 Console: http://localhost:8080/h2-console");
        System.out.println("   - JDBC URL: jdbc:h2:mem:librarydb");
        System.out.println("   - Username: sa");
        System.out.println("   - Password: (empty)");
        System.out.println("========================================\n");
    }
}