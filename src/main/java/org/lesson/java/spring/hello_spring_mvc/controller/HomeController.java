package org.lesson.java.spring.hello_spring_mvc.controller;

import org.lesson.java.spring.hello_spring_mvc.service.LibroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class HomeController{ 
    
    private final LibroService service;


    public HomeController(LibroService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(){
        return "home";
    }

    @GetMapping("/contatti")
    public String contatti(){

        return "contatti";
    }

    @GetMapping("/libri")
    public String libri(Model model, @RequestParam(value = "title") String title ){

        model.addAttribute("title" , title);
        return "libri";
    }


    @GetMapping("/libri/book/{id}")
    public String libroById( @PathVariable("id") String bookId , Model model) {

        model.addAttribute("bookDetail" , service.getDetail(bookId));
        return "libroId";
    }
}

