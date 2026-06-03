package com.intrasupport;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class IntrasupportBackendApplication {

    // FR/EN: Point d entree de l application. / Application entry point.
    public static void main(String[] args) {
        SpringApplication.run(IntrasupportBackendApplication.class, args);
    }
}
