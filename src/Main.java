import model.*;

import static services.CadastroService.*;

static Scanner scan = new Scanner(System.in);

void main() {
    while(true){
        System.out.println("""
                1 - Cadastrar model.Professor
                2 - Cadastrar model.Curso
                3 - Cadastrar model.Aluno
                4 - Matricular model.Aluno
                5 - Cadastrar Conteúdo
                6 - Cadastrar Aulas
                7 - Gerar Certificado
                0 - Sair
                """);

        int opcao = scan.nextInt();
        scan.nextLine();

        switch (opcao) {
            case 1 -> criarProfessor();
            case 2 -> criarCurso();
            case 3 -> criarAluno();
            case 4 -> matricularAluno();
            case 5 -> criarConteudo();
            case 6 -> criarAula();
            case 0 -> System.exit(0);
            default -> System.out.println("Opção Inválida!");
        }
    }
}
