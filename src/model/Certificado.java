package model;

import java.util.Date;

public class Certificado {

    private Aluno aluno;
    private Curso curso;
    private Date dataEmissao;

    public Certificado(Aluno aluno, Curso curso, Date dataEmissao) {
        this.aluno = aluno;
        this.curso = curso;
        this.dataEmissao = dataEmissao;
    }

    public Certificado() {
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Date getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(Date dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    @Override
    public String toString() {
        return """
                -----------------------------
                CERTIFICADO DE CONCLUSÃO
                Aluno: %s
                Curso: %s
                Data: %s
                -----------------------------
                """.formatted(
                aluno.getNome(),
                curso.getNome(),
                dataEmissao.toString()
        );
    }
}
