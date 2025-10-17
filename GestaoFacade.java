import java.util.Scanner;

public class GestaoFacade {
    private GestaoEscolar gestao;
    private Scanner scanner;

    public GestaoFacade(GestaoEscolar gestao, Scanner scanner) {
        this.gestao = gestao;
        this.scanner = scanner;
    }

    public void cadastroRapidoAluno() {
        System.out.println("\n=== CADASTRO RÁPIDO DE ALUNO ===");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        System.out.print("Curso: ");
        String curso = scanner.nextLine();

        Aluno aluno = EntityFactory.createAluno(
                gestao.getNextAlunoId(), nome, email, telefone, matricula, curso
        );
        gestao.getAlunoRepository().add(aluno);
        gestao.getAlunoRepository().saveToFile();

        System.out.println("✅ Aluno cadastrado via Facade!");
    }

    public void relatorioGeral() {
        System.out.println("\n=== RELATÓRIO GERAL DA INSTITUIÇÃO ===");
        System.out.println("📊 ALUNOS: " + gestao.getAlunoRepository().getAll().size() + " cadastrados");
        System.out.println("👥 FUNCIONÁRIOS: " + gestao.getFuncionarioRepository().getAll().size() + " ativos");
        System.out.println("🎓 CURSOS: " + gestao.getCursoRepository().getAll().size() + " disponíveis");
        System.out.println("📚 TURMAS: " + gestao.getTurmaRepository().getAll().size() + " em andamento");
        System.out.println("💰 MENSALIDADES: " + gestao.getMensalidadeRepository().getAll().size() + " registradas");
    }

    public void inicializacaoSistema() {
        System.out.println("🔄 Inicializando módulos do sistema...");
        gestao.carregarTodosDados();
        System.out.println("✅ Todos os dados foram carregados!");
    }

    public void encerramentoSistema() {
        System.out.println("🔄 Salvando todos os dados...");
        gestao.salvarTodosDados();
        System.out.println("✅ Sistema encerrado com segurança!");
    }
}