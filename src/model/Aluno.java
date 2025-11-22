package model;

import java.util.ArrayList;

public class Aluno {

    private String nome;
    private String email;
    private String senha;
    private ArrayList<Curso> cursosMatriculados;

    public Aluno(String nome, String email, String senha) {
        setNome(nome);
        setEmail(email);
        setSenha(senha);
        this.cursosMatriculados = new ArrayList<>();
    }

    public Aluno() {
        this.cursosMatriculados = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email não pode ser vazio.");
        }
        this.email = email.trim();
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Senha não pode ser vazia.");
        }
        this.senha = senha;
    }

    public ArrayList<Curso> getCursosMatriculados() {
        return cursosMatriculados;
    }

    public void addCurso(Curso curso) {
        if (curso != null) {
            cursosMatriculados.add(curso);
        }
    }

    @Override
    public String toString() {
        return "model.Aluno: " + nome + " (" + email + ")";
    }
}
