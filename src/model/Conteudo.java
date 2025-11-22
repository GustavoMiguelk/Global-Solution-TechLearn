package model;

public class Conteudo {
    private String nome;
    private String descricao;
    private Curso curso;

    public Conteudo(String nome, String descricao, Curso curso) {
        this.nome = nome;
        this.descricao = descricao;
        this.curso = curso;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public Curso getCurso() { return curso; }

    @Override
    public String toString() {
        return nome + " - " + descricao;
    }

    public void add(Aula aula) {
    }
}
