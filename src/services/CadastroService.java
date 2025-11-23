package services;

import model.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class CadastroService {
    static Scanner scan = new Scanner(System.in);

    static ArrayList<Curso> cursos = new ArrayList<>();
    static ArrayList<Aluno> alunos = new ArrayList<>();
    static ArrayList<Professor> professores = new ArrayList<>();
    static ArrayList<Certificado> certificados = new ArrayList<>();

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
                System.out.println(professor);

                int codAcesso = professores.size() - 1;

                System.out.println("Seu codigo de acesso é: " + codAcesso);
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

        if(codigo < 0 || codigo > professores.size()) {
            System.out.println("Código inválido!");
            return;
        }

        System.out.println("Insira sua senha: ");
        String senha = scan.nextLine();

        Professor prof = professores.get(codigo);

        if (senha.equals(prof.getSenha())) {
            System.out.println("Nome do Curso: ");
            String nome = scan.nextLine();

            System.out.println("Descrição: ");
            String descricao = scan.nextLine();

            System.out.println("Horas de Curso(Insira um valor Inteiro): ");
            int duracao = scan.nextInt();
            scan.nextLine();

            Curso curso = new Curso();
            curso.setNome(nome);
            curso.setDescricao(descricao);
            curso.setDuracao(duracao);
            curso.setProfessor(prof);

            cursos.add(curso);

            System.out.println("Curso cadastrado.");
            System.out.println(curso);
        } else {
            System.out.println("Senha incorreta!");
        }
    }

    public static void criarAluno() {
        System.out.println("Nome: ");
        String nome = scan.nextLine();

        System.out.println("Email: ");
        String email = scan.nextLine();

        System.out.println("Senha: ");
        String senha = scan.nextLine();

        while (true) {
            System.out.println("Confirme sua senha: ");
            String confirmarSenha = scan.nextLine();

            if (senha.equals(confirmarSenha)) {

                Aluno aluno = new Aluno();
                aluno.setNome(nome);
                aluno.setEmail(email);
                aluno.setSenha(senha);

                alunos.add(aluno);

                System.out.println("Aluno cadastrado.");

                int codAcesso = alunos.size() - 1;

                System.out.println("Seu codigo de acesso é: " + codAcesso);

                if (cursos.isEmpty()) {
                    System.out.println("Nenhum curso disponível para matrícula.");
                    return;
                }

                System.out.println("Deseja se matricular em curso? (s/n)");
                String resposta = scan.nextLine().toLowerCase();

                if (resposta.equals("s")) {
                    System.out.println("Escolha o curso: ");

                    for (int i = 0; i < cursos.size(); i++) {
                        System.out.println(i + " - " + cursos.get(i).getNome());
                    }

                    int idCurso = scan.nextInt();
                    scan.nextLine();

                    Curso cursoEscolhido = cursos.get(idCurso);
                    cursoEscolhido.addAluno(aluno);
                    aluno.addCurso(cursoEscolhido);

                    System.out.println("Matrícula realizada com sucesso!");
                    System.out.println("Aluno: " + aluno.getNome());
                    System.out.println("Curso: " + cursoEscolhido.getNome());
                    break;
                } else {
                    return;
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

        Aluno aluno = alunos.get(codigo);

        System.out.println("Insira sua senha: ");
        String senha = scan.nextLine();

        if(senha.equals(aluno.getSenha())){
            for(int index = 0; index < cursos.size(); index++){
                System.out.println(index + " - " + cursos.get(index).getNome());
            }

            System.out.println("Selecione o curso que deseja se inscrever: ");
            int opcao = scan.nextInt();
            scan.nextLine();

            Curso cursoEscolhido = cursos.get(opcao);

            cursoEscolhido.addAluno(aluno);
            aluno.addCurso(cursoEscolhido);

            System.out.println("Matrícula realizada com sucesso!");
            System.out.println("Aluno: " + aluno.getNome());
            System.out.println("Curso: " + cursoEscolhido.getNome());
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
            System.out.println(conteudo);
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

        if (codigo < 0 || codigo >= professores.size()) {
            System.out.println("Professor não encontrado!");
            return;
        }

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
            System.out.println(aula);
        }
    }

    public static void gerarCertificado(){
        if(alunos.isEmpty()){
            System.out.println("Erro ao encontrar aluno.");
            return;
        }

        System.out.println("Digite seu código de aluno: ");
        int codigo = scan.nextInt();
        scan.nextLine();

        if(codigo < 0 || codigo >= alunos.size()){
            System.out.println("Aluno não encontrado!");
            return;
        }

        Aluno aluno = alunos.get(codigo);

        System.out.println("Digite sua senha: ");
        String senha = scan.nextLine();

        if(!senha.equals(aluno.getSenha())){
            System.out.println("Código ou senha incorretos.");
            return;
        }

        System.out.println("Selecione o curso para gerar o certificado: ");

        for(int index = 0; index < aluno.getCursosMatriculados().size(); index++){
            System.out.println(index + " - " + aluno.getCursosMatriculados().get(index).getNome());
        }

        int idCurso = scan.nextInt();
        scan.nextLine();

        if(idCurso < 0 || idCurso > aluno.getCursosMatriculados().size()){
            System.out.println("Curso inválido");
            return;
        }

        Curso curso = aluno.getCursosMatriculados().get(idCurso);

        Certificado certificado = new Certificado(aluno, curso, new Date());
        certificados.add(certificado);

        System.out.println(certificado);
    }
}
