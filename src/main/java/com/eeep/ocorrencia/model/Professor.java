package com.eeep.ocorrencia.model;

public class Professor {

    private Integer matricula;
    private String nome;
    private String disciplina;
    private String email;
    private char sexo;

    public Professor() {
    }

    public Professor(Integer matricula,
                     String nome,
                     String disciplina,
                     String email,
                     char sexo) {

        this.matricula = matricula;
        this.nome = nome;
        this.disciplina = disciplina;
        this.email = email;
        this.sexo = sexo;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
}