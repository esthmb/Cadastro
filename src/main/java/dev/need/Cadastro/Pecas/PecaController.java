package dev.need.Cadastro.Pecas;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping
@RestController
public class PecaController {

    @GetMapping("/cadastro")
    public String cadastro(){
        return "Essa é a tela de cadastro";
    }







}
