package com.eeep.ocorrencia.controller;

import com.eeep.ocorrencia.model.Professor;
import com.eeep.ocorrencia.repository.ProfessorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.print.attribute.standard.PresentationDirection;

@Controller
public class ProfessorController {

    private final ProfessorRepository repository;

    public ProfessorController(
            ProfessorRepository repository) {

        this.repository = repository;
    }

    @GetMapping("/")
    public String pagInicial(){
        return "redirect:/professor";
    }


    @GetMapping("/professor")
    public String abrirFormulario(Model model) {

        model.addAttribute(
                "listaProfessores",
                repository.listarTodos()
        );

        model.addAttribute(
                "professor",
                new Professor()
        );

        return "cadastro";
    }

    @PostMapping("/professor/salvar")
    public String salvarProfessor(
            @ModelAttribute Professor professor) {

        repository.salvar(professor);

        return "redirect:/professor";
    }
    @PostMapping("/professor/limpar")
    public String limparProfessores() {

        repository.limparTodos();

        return "redirect:/professor";
    }
    @PostMapping("/professor/deletar")
    public String deletarProfessor(@RequestParam String matricula) {

        repository.removerPorMatricula(matricula);

        return "redirect:/professor";
    }

}