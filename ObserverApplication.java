package br.edu.imepac;

import br.edu.imepac.application.SpringBootApplication;

import javax.swing.*;

@SpringBootApplication
public class ObserverApplication {
    public static void main(String[] args) {
        SpringApplication.run(ObserverApplication.class, args);

        System.out.println("teste");
    }

}
