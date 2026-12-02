package com.sistema.educacional;

import com.sistema.educacional.ui.MenuPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EducacionalApplication implements CommandLineRunner {

    @Autowired
    private MenuPrincipal menuPrincipal;

    public static void main(String[] args) {
        SpringApplication.run(EducacionalApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("==================================================");
        System.out.println("  SISTEMA DE GESTÃO EDUCACIONAL (SPRING BOOT)     ");
        System.out.println("==================================================");
        menuPrincipal.exibirMenu();
    }
}