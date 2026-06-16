package com.eeep.ocorrencia.controller;

import com.eeep.ocorrencia.model.Aluno;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AlunoController {

    @GetMapping("/aluno")
    public String abrirFormulario(Model model) {

        List<Aluno> alunos = new ArrayList<>();

        alunos.add(new Aluno(1, "Israel", "M"));
        alunos.add(new Aluno(2, "Maria", "F"));
        alunos.add(new Aluno(3, "João", "M"));
        alunos.add(new Aluno(4, "Pedro", "M"));

        model.addAttribute("listaAlunos", alunos);
        model.addAttribute("aluno", new Aluno());

        return "cadastroAluno";
    }

    @PostMapping("/aluno/salvar")
    public String salvarAluno(@ModelAttribute Aluno aluno) {

        System.out.println("Número: " + aluno.getNumero());
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Sexo: " + aluno.getSexo());

        return "redirect:/aluno";
    }
}