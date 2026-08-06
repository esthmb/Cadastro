package dev.need.Cadastro;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping
@RestController
public class Controller {

    @GetMapping("/cadastro")
    public String cadastro(){
        return "Essa é a tela de cadastro";
    }







}
