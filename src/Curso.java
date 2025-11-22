import java.util.ArrayList;

public class Curso {
    private String nome;
    private String descricao;
    private int duracao;
    private Professor professor;

    private ArrayList<Conteudo> conteudos = new ArrayList<>();

    public Curso(String nome, String descricao, int duracao, Professor professor) {
        this.nome = nome;
        this.descricao = descricao;
        this.duracao = duracao;
        this.professor = professor;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public int getDuracao() { return duracao; }
    public Professor getProfessor() { return professor; }

    public void addConteudo(Conteudo c) {
        conteudos.add(c);
    }

    public ArrayList<Conteudo> getConteudos() {
        return conteudos;
    }

    @Override
    public String toString() {
        return nome + " | " + descricao + " | Professor: " + professor.getNome();
    }
}
