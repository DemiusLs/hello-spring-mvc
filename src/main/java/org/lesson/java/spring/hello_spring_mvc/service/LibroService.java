package org.lesson.java.spring.hello_spring_mvc.service;

import org.springframework.stereotype.Service;

@Service
public class LibroService {

    public String getDetail(String id) {
        // Qui metti la logica vera. Per ora simuliamo.
        return "Dettaglio del libro con id: " + id;
    }
}
