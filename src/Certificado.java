public class Certificado {
    private Curso curso;
    private Aluno aluno;
    private String codigo;

    public Certificado(Curso curso, Aluno aluno, String codigo) {
        this.curso = curso;
        this.aluno = aluno;
        this.codigo = codigo;
    }

    public Curso getCurso() { return curso; }
    public Aluno getAluno() { return aluno; }
    public String getCodigo() { return codigo; }

    @Override
    public String toString() {
        return "Certificado - " + aluno.getNome() + " concluiu " +
                curso.getNome() + " | Código: " + codigo;
    }
}
