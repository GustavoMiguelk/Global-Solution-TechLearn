static Scanner scan = new Scanner(System.in);

static ArrayList<Curso> cursos = new ArrayList<>();
static ArrayList<Aluno> alunos = new ArrayList<>();
static ArrayList<Professor> professores = new ArrayList<>();
static ArrayList<Certificado> certificados = new ArrayList<>();


void main() {
    while(true){
        System.out.println("""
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
            case 0 -> System.exit(0);
            default -> System.out.println("Opção Inválida!");
        }
    }
}

public static void criarProfessor() {
    System.out.println("Nome: ");
    String nome = scan.nextLine();

    System.out.println("Email: ");
    String email = scan.nextLine();

    System.out.println("Senha: ");
    String senha = scan.nextLine();

    while (true) {
        System.out.println("Confirme sua senha:");
        String confirmarSenha = scan.nextLine();

        if (senha.equals(confirmarSenha)) {

            Professor professor = new Professor();
            professor.setNome(nome);
            professor.setEmail(email);
            professor.setSenha(senha);

            professores.add(professor);

            System.out.println("Professor cadastrado com sucesso!");
            break;
        }
    }
}

public static void criarCurso() {
    if (professores.isEmpty()) {
        System.out.println("Cadastre um professor antes!");
        return;
    }

    System.out.println("Insira seu código de professor:");
    int codigo = scan.nextInt();
    scan.nextLine();

    System.out.println("Insira sua senha: ");
    String senha = scan.nextLine();

    Professor prof = professores.get(codigo);

    if (senha.equals(prof.getSenha())) {
        System.out.println("Nome do Curso: ");
        String nome = scan.nextLine();

        System.out.println("Descrição: ");
        String descricao = scan.nextLine();

        System.out.println("Duração (em horas): ");
        int duracao = scan.nextInt();
        scan.nextLine();

        Curso curso = new Curso();
        curso.setNome(nome);
        curso.setDescricao(descricao);
        curso.setDuracao(duracao);
        curso.setProfessor(prof);

        cursos.add(curso);

        System.out.println("Curso cadastrado.");
    } else {
        System.out.println("Senha incorreta!");
    }
}

public static void criarAluno(){
    System.out.println("Nome: ");
    String nome = scan.nextLine();

    System.out.println("Email: ");
    String email = scan.nextLine();

    System.out.println("Senha: ");
    String senha = scan.nextLine();

    while(true){
        System.out.println("Confirme sua senha: ");
        String confirmarSenha = scan.nextLine();

        if(senha.equals(confirmarSenha)){
            Aluno aluno = new Aluno(nome, email, senha);
            alunos.add(aluno);

            System.out.println("Aluno cadastrado.");

            if(cursos.isEmpty()){
                System.out.println("Nenhum curso disponível para matrícula.");
                return;
            }

            System.out.println("Deseja se matricular em curso? (s/n)");
            String resposta = scan.nextLine().toLowerCase();

            if(resposta.equals("s")){
                System.out.println("Escolha o curso: ");
                for(int index = 0; index < cursos.size(); index++){
                    System.out.println(index + " - " + cursos.get(index).getNome());
                }

                int idCurso =  scan.nextInt();
                scan.nextLine();

                System.out.println("Aluno matriculado no curso: " + cursos.get(idCurso).getNome());
                break;
            }
        }
    }
}

public static void matricularAluno(){
    if(alunos.isEmpty()){
        System.out.println("Erro ao encontrar aluno!");
        return;
    }

    if(cursos.isEmpty()){
        System.out.println("Erro ao encontrar curso!");
        return;
    }

    System.out.println("Insira seu código de aluno: ");
    int codigo = scan.nextInt();
    scan.nextLine();

    System.out.println("Insira sua senha: ");
    String senha = scan.nextLine();

    if(senha.equals(alunos.get(codigo).getSenha())){
        for(int index = 0; index < cursos.size(); index++){
            System.out.println(index + " - " + cursos.get(index).getNome());
        }

        System.out.println("Selecione o curso que deseja se inscrever: ");
        int opcao = scan.nextInt();
        scan.nextLine();

        System.out.println("Aluno matriculado no curso: " + cursos.get(opcao).getNome());
    } else {
        System.out.println("Senha incorreta!");
    }
}

public static void criarConteudo(){
    if(cursos.isEmpty()){
        System.out.println("Nenhum curso cadastrado");
        return;
    }

    if(professores.isEmpty()){
        System.out.println("Erro ao encontrar um professor!");
        return;
    }

    System.out.println("Digite seu código de professor: ");
    int codigo = scan.nextInt();
    scan.nextLine();

    System.out.println("Digite a senha: ");
    String senha = scan.nextLine();

    if(senha.equals(professores.get(codigo).getSenha())){
        ArrayList<Curso> cursosProfessor = new ArrayList<>();

        for (Curso curso : cursos) {
            if(curso.getProfessor() == professores.get(codigo)){
                cursosProfessor.add(curso);
            }
        }

        if(cursosProfessor.isEmpty()){
            System.out.println("Cadastre um curso para prosseguir!");
            return;
        }

        for (int index = 0; index < cursosProfessor.size(); index++) {
            System.out.println(index + " - " + cursosProfessor.get(index).getNome());
        }

        System.out.println("Escolha o curso: ");
        int idCurso = scan.nextInt();
        scan.nextLine();

        Curso cursoEscolhido = cursosProfessor.get(idCurso);

        System.out.println("Nome do conteúdo: ");
        String nome = scan.nextLine();

        System.out.println("Descrição: ");
        String descricao = scan.nextLine();

        Conteudo conteudo = new Conteudo(nome, descricao, cursoEscolhido);
        cursoEscolhido.addConteudo(conteudo);

        System.out.println("Conteudo cadastrado.");
    } else {
        System.out.println("Senha incorreta!");
    }
}

public static void criarAula(){
    if(professores.isEmpty()){
        System.out.println("Erro ao encontrar professor.");
        return;
    }

    System.out.println("Digite seu código de professor: ");
    int codigo = scan.nextInt();
    scan.nextLine();

    System.out.println("Digite a senha: ");
    String senha = scan.nextLine();

    if(senha.equals(professores.get(codigo).getSenha())){
        ArrayList<Curso> cursosProfessor = new ArrayList<>();

        for (Curso curso : cursos) {
            if(curso.getProfessor() == professores.get(codigo)){
                cursosProfessor.add(curso);
            }
        }

        if(cursosProfessor.isEmpty()){
            System.out.println("Cadastre um curso para prosseguir!");
            return;
        }

        for (int index = 0; index < cursosProfessor.size(); index++) {
            System.out.println(index + " - " + cursosProfessor.get(index).getNome());
        }

        System.out.println("Escolha o curso: ");
        int idCurso = scan.nextInt();
        scan.nextLine();

        Curso cursoEscolhido = cursosProfessor.get(idCurso);

        if (cursoEscolhido.getConteudos().isEmpty()) {
            System.out.println("Esse curso não possui conteúdos!");
            return;
        }

        for (int index = 0; index < cursoEscolhido.getConteudos().size(); index++) {
            System.out.println(index + " - " + cursoEscolhido.getConteudos().get(index).getNome());
        }

        System.out.println("Escolha o conteúdo: ");
        int idConteudo = scan.nextInt();
        scan.nextLine();

        Conteudo conteudoEscolhido = cursoEscolhido.getConteudos().get(idConteudo);

        System.out.println("Nome da aula: ");
        String nome = scan.nextLine();

        System.out.println("Descrição da Aula");
        String descricao = scan.nextLine();

        Aula aula = new Aula(nome, descricao, conteudoEscolhido);

        conteudoEscolhido.add(aula);

        System.out.println("Aula cadastrada.");
    }
}
