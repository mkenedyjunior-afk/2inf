package com.eeep.ocorrencia.repository;

import com.eeep.ocorrencia.model.Professor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProfessorRepository {

    private final List<Professor> professores = new ArrayList<>();

    public ProfessorRepository() {


    }

    public void salvar(Professor professor) {
        professores.add(professor);
    }

    public List<Professor> listarTodos() {
        return professores;
    }
}