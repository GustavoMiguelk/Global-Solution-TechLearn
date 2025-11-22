package model;

import java.util.ArrayList;

public class Curso {

    private String nome;
    private String descricao;
    private int duracao;
    private Professor professor;
    private ArrayList<Conteudo> conteudos;
    private ArrayList<Aluno> alunos;

    public Curso(String nome, String descricao, int duracao, Professor professor) {
        setNome(nome);
        setDescricao(descricao);
        setDuracao(duracao);
        setProfessor(professor);
        this.conteudos = new ArrayList<>();
        this.alunos = new ArrayList<>();
    }

    public Curso() {
        this.conteudos = new ArrayList<>();
        this.alunos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do curso não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descrição não pode ser vazia.");
        }
        this.descricao = descricao.trim();
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        if (duracao <= 0) {
            throw new IllegalArgumentException("Duração deve ser maior que zero.");
        }
        this.duracao = duracao;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        if (professor == null) {
            throw new IllegalArgumentException("O curso precisa ter um professor.");
        }
        this.professor = professor;
    }

    public ArrayList<Conteudo> getConteudos() {
        return conteudos;
    }

    public void addConteudo(Conteudo conteudo) {
        if (conteudo != null) {
            conteudos.add(conteudo);
        }
    }

    public ArrayList<Aluno> getAlunos() {
        return alunos;
    }

    public void addAluno(Aluno aluno) {
        if (aluno != null) {
            alunos.add(aluno);
        }
    }

    @Override
    public String toString() {
        return "model.Curso: " + nome + " | model.Professor: " + professor.getNome();
    }
}
