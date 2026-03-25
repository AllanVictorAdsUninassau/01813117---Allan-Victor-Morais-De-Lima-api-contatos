package com.contatos.api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contatos")
public class ContatoController {

    @PostMapping
    public String criarContato() {
        return "Contato criado com sucesso!";
    }

    @GetMapping
    public String listarContatos() {
        return "Lista de contatos retornada com sucesso!";
    }

    @PutMapping("/{id}")
    public String atualizarContato(@PathVariable int id) {
        return "Contato " + id + " atualizado com sucesso!";
    }

    @DeleteMapping("/{id}")
    public String deletarContato(@PathVariable int id) {
        return "Contato " + id + " deletado com sucesso!";
    }
}