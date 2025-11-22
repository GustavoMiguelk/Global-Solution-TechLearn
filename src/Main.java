import model.*;

import static services.CadastroService.*;

static Scanner scan = new Scanner(System.in);

void main() {
    while(true){
        System.out.println("""
                Bem Vindo(a) a Plataforma Tech Learn! Como deseja prosseguir?
                1 - Cadastrar Professor
                2 - Cadastrar Curso
                3 - Cadastrar Aluno
                4 - Matricular Aluno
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
            case 7 -> gerarCertificado();
            case 0 -> System.exit(0);
            default -> System.out.println("Opção Inválida!");
        }
    }
}
