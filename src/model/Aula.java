package model;

public class Aula {
    private String nome;
    private String descricao;
    private Conteudo conteudo;

    public Aula(String nome, String descricao, Conteudo conteudo) {
        this.nome = nome;
        this.descricao = descricao;
        this.conteudo = conteudo;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public Conteudo getConteudo() { return conteudo; }

    @Override
    public String toString() {
        return "model.Aula: " + nome + " (" + descricao + ")";
    }
}
