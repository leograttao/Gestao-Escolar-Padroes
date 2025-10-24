import java.util.*;

public class GestaoEscolar {
    // Repositories
    private SimpleRepository<Aluno> alunoRepo;
    private SimpleRepository<Funcionario> funcionarioRepo;
    private SimpleRepository<Mensalidade> mensalidadeRepo;
    private SimpleRepository<Curso> cursoRepo;
    private SimpleRepository<Disciplina> disciplinaRepo;
    private SimpleRepository<Turma> turmaRepo;

    private Scanner scanner;
    private GestaoFacade facade;
    private GerenciadorNotificacoes gerenciadorNotificacoes;

    // IDs sequenciais
    private int nextAlunoId = 1;
    private int nextFuncionarioId = 1;
    private int nextMensalidadeId = 1;
    private int nextCursoId = 1;
    private int nextDisciplinaId = 1;
    private int nextTurmaId = 1;

    public GestaoEscolar() {
        // Inicializa repositories com os conversores
        this.alunoRepo = new SimpleRepository<>("alunos.txt",
                Aluno::fromFileString, Aluno::toFileString);

        this.funcionarioRepo = new SimpleRepository<>("funcionarios.txt",
                Funcionario::fromFileString, Funcionario::toFileString);

        this.mensalidadeRepo = new SimpleRepository<>("mensalidades.txt",
                Mensalidade::fromFileString, Mensalidade::toFileString);

        this.cursoRepo = new SimpleRepository<>("cursos.txt",
                Curso::fromFileString, Curso::toFileString);

        this.disciplinaRepo = new SimpleRepository<>("disciplinas.txt",
                Disciplina::fromFileString, Disciplina::toFileString);

        this.turmaRepo = new SimpleRepository<>("turmas.txt",
                Turma::fromFileString, Turma::toFileString);

        this.scanner = new Scanner(System.in);
        this.facade = new GestaoFacade(this, scanner);

        // Configurar Observer Pattern
        this.gerenciadorNotificacoes = new GerenciadorNotificacoes();
        gerenciadorNotificacoes.adicionarObservador(new NotificadorConsole());

        carregarTodosDados();
    }

    // GETTERS para os repositories
    public SimpleRepository<Aluno> getAlunoRepository() {
        return alunoRepo;
    }
    public SimpleRepository<Funcionario> getFuncionarioRepository() {
        return funcionarioRepo;
    }
    public SimpleRepository<Mensalidade> getMensalidadeRepository() {
        return mensalidadeRepo;
    }
    public SimpleRepository<Curso> getCursoRepository() {
        return cursoRepo;
    }
    public SimpleRepository<Disciplina> getDisciplinaRepository() {
        return disciplinaRepo;
    }
    public SimpleRepository<Turma> getTurmaRepository() {
        return turmaRepo;
    }

    public int getNextAlunoId() {
        return nextAlunoId++;
    }
    public int getNextFuncionarioId() {
        return nextFuncionarioId++;
    }
    public int getNextMensalidadeId() {
        return nextMensalidadeId++;
    }
    public int getNextCursoId() {
        return nextCursoId++;
    }
    public int getNextDisciplinaId() {
        return nextDisciplinaId++;
    }
    public int getNextTurmaId() {
        return nextTurmaId++;
    }

    public Scanner getScanner() {
        return scanner;
    }

    // ========== MÉTODOS DE PERSISTÊNCIA ==========
    public void carregarTodosDados() {
        alunoRepo.loadFromFile();
        funcionarioRepo.loadFromFile();
        mensalidadeRepo.loadFromFile();
        cursoRepo.loadFromFile();
        disciplinaRepo.loadFromFile();
        turmaRepo.loadFromFile();
        System.out.println("✅ Dados carregados com sucesso!");
    }

    public void salvarTodosDados() {
        alunoRepo.saveToFile();
        funcionarioRepo.saveToFile();
        mensalidadeRepo.saveToFile();
        cursoRepo.saveToFile();
        disciplinaRepo.saveToFile();
        turmaRepo.saveToFile();
        System.out.println("💾 Todos os dados foram salvos!");
    }

    // ========== MÉTODOS PRINCIPAIS ==========
    public void iniciarSistema() {
        System.out.println("=== SISTEMA DE GESTÃO ESCOLAR ===");
        facade.inicializacaoSistema();

        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: gerenciarAlunos();
                break;
                case 2: gerenciarFuncionarios();
                break;
                case 3: gerenciarMensalidades();
                break;
                case 4: gerenciarCursos();
                break;
                case 5: gerenciarDisciplinas();
                break;
                case 6: gerenciarTurmas();
                break;
                case 7: facade.relatorioGeral();
                break;
                case 8: facade.cadastroRapidoAluno();
                break;
                case 0:
                    facade.encerramentoSistema();
                    System.out.println("👋 Saindo do sistema...");
                    break;
                default: System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1 - Gerenciar Alunos");
        System.out.println("2 - Gerenciar Funcionários");
        System.out.println("3 - Gerenciar Mensalidades");
        System.out.println("4 - Gerenciar Cursos");
        System.out.println("5 - Gerenciar Disciplinas");
        System.out.println("6 - Gerenciar Turmas");
        System.out.println("7 - Relatório Geral");
        System.out.println("8 - Cadastro Rápido");
        System.out.println("0 - Sair e Salvar");
        System.out.print("Escolha uma opção: ");
    }

    // ========== GERENCIAMENTO DE ALUNOS ==========
    private void gerenciarAlunos() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR ALUNOS ===");
            System.out.println("1 - Listar Alunos");
            System.out.println("2 - Cadastrar Aluno");
            System.out.println("3 - Editar Aluno");
            System.out.println("4 - Remover Aluno");
            System.out.println("5 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: listarAlunos(); break;
                case 2: cadastrarAluno(); break;
                case 3: editarAluno(); break;
                case 4: removerAluno(); break;
            }
        } while (opcao != 5);
    }

    // ========== GERENCIAMENTO DE FUNCIONÁRIOS ==========
    private void gerenciarFuncionarios() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR FUNCIONÁRIOS ===");
            System.out.println("1 - Listar Funcionários");
            System.out.println("2 - Cadastrar Funcionário");
            System.out.println("3 - Editar Funcionário");
            System.out.println("4 - Remover Funcionário");
            System.out.println("5 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: listarFuncionarios(); break;
                case 2: cadastrarFuncionario(); break;
                case 3: editarFuncionario(); break;
                case 4: removerFuncionario(); break;
            }
        } while (opcao != 5);
    }

    public void aplicarEstrategiaDesconto() {
        System.out.println("\n🎯 === APLICAR ESTRATÉGIA DE DESCONTO ===");

        System.out.print("ID da Mensalidade: ");
        int mensalidadeId = scanner.nextInt();
        scanner.nextLine();

        Mensalidade mensalidade = buscarMensalidadePorId(mensalidadeId);
        if (mensalidade == null) {
            System.out.println("❌ Mensalidade não encontrada!");
            return;
        }

        if (mensalidade.isPaga()) {
            System.out.println("❌ Mensalidade já está paga - não pode alterar!");
            return;
        }

        System.out.println("\n💰 Mensalidade Atual:");
        System.out.println("Valor Base: R$ " + mensalidade.getValorBase());
        System.out.println("Valor Final: R$ " + mensalidade.getValorFinal());
        System.out.println("Desconto: " + mensalidade.getDescricaoDesconto());

        System.out.println("\n🎪 ESCOLHA NOVA ESTRATÉGIA:");
        System.out.println("1 - Valor Completo (sem desconto)");
        System.out.println("2 - Bolsa de 10%");
        System.out.println("3 - Bolsa de 20%");
        System.out.println("4 - Bolsa de 50%");
        System.out.println("5 - Desconto Familiar (20%)");
        System.out.print("Escolha: ");

        int opcao = scanner.nextInt();
        scanner.nextLine();

        CalculoMensalidadeStrategy novaEstrategia;

        switch (opcao) {
            case 1:
                novaEstrategia = EntityFactory.getEstrategiaCompleta();
                break;
            case 2:
                novaEstrategia = EntityFactory.getEstrategiaBolsa10();
                break;
            case 3:
                novaEstrategia = EntityFactory.getEstrategiaBolsa20();
                break;
            case 4:
                novaEstrategia = EntityFactory.getEstrategiaBolsa50();
                break;
            case 5:
                novaEstrategia = EntityFactory.getEstrategiaFamiliar();
                break;
            default:
                System.out.println("❌ Opção inválida!");
                return;
        }

        // Cria nova mensalidade com estratégia
        Mensalidade novaMensalidade = EntityFactory.createMensalidade(
                mensalidade.getId(),
                mensalidade.getAlunoId(),
                mensalidade.getValorBase(),
                mensalidade.getMesReferencia(),
                mensalidade.getDataVencimento(),
                novaEstrategia
        );
        novaMensalidade.setPaga(mensalidade.isPaga());

        // Substitui no repositório
        mensalidadeRepo.remove(mensalidade);
        mensalidadeRepo.add(novaMensalidade);
        mensalidadeRepo.saveToFile();

        System.out.println("✅ Estratégia aplicada com sucesso!");
        System.out.println("📊 Novo valor: R$ " + novaMensalidade.getValorFinal());
        System.out.println("🎁 Desconto: " + novaMensalidade.getDescricaoDesconto());
    }

    // ========== GERENCIAMENTO DE MENSALIDADES ==========
    private void gerenciarMensalidades() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR MENSALIDADES ===");
            System.out.println("1 - Listar Mensalidades");
            System.out.println("2 - Gerar Mensalidade");
            System.out.println("3 - Pagar Mensalidade");
            System.out.println("4 - Remover Mensalidade");
            System.out.println("5 - Aplicar Estratégia de Desconto");
            System.out.println("6 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: listarMensalidades(); break;
                case 2: gerarMensalidade(); break;
                case 3: pagarMensalidade(); break;
                case 4: removerMensalidade(); break;
                case 5: aplicarEstrategiaDesconto(); break;
            }
        } while (opcao != 5);
    }

    // ========== GERENCIAMENTO DE CURSOS ==========
    private void gerenciarCursos() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR CURSOS ===");
            System.out.println("1 - Listar Cursos");
            System.out.println("2 - Cadastrar Curso");
            System.out.println("3 - Editar Curso");
            System.out.println("4 - Remover Curso");
            System.out.println("5 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: listarCursos(); break;
                case 2: cadastrarCurso(); break;
                case 3: editarCurso(); break;
                case 4: removerCurso(); break;
            }
        } while (opcao != 5);
    }

    // ========== GERENCIAMENTO DE DISCIPLINAS ==========
    private void gerenciarDisciplinas() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR DISCIPLINAS ===");
            System.out.println("1 - Listar Disciplinas");
            System.out.println("2 - Cadastrar Disciplina");
            System.out.println("3 - Editar Disciplina");
            System.out.println("4 - Remover Disciplina");
            System.out.println("5 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: listarDisciplinas(); break;
                case 2: cadastrarDisciplina(); break;
                case 3: editarDisciplina(); break;
                case 4: removerDisciplina(); break;
            }
        } while (opcao != 5);
    }

    // ========== GERENCIAMENTO DE TURMAS ==========
    private void gerenciarTurmas() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR TURMAS ===");
            System.out.println("1 - Listar Turmas");
            System.out.println("2 - Criar Turma");
            System.out.println("3 - Editar Turma");
            System.out.println("4 - Remover Turma");
            System.out.println("5 - Matricular Aluno");
            System.out.println("6 - Desmatricular Aluno");
            System.out.println("7 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: listarTurmas(); break;
                case 2: criarTurma(); break;
                case 3: editarTurma(); break;
                case 4: removerTurma(); break;
                case 5: matricularAlunoEmTurma(); break;
                case 6: desmatricularAlunoDeTurma(); break;
            }
        } while (opcao != 7);
    }

    // ========== MÉTODOS DE ALUNO ==========
    public void listarAlunos() {
        System.out.println("\n=== LISTA DE ALUNOS ===");
        if (alunoRepo.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            for (Aluno aluno : alunoRepo.getAll()) {
                System.out.println(aluno);
            }
        }
    }

    public void cadastrarAluno() {
        System.out.print("Nome do aluno: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        System.out.println("Cursos disponíveis:");
        for (Curso curso : cursoRepo.getAll()) {
            System.out.println(" - " + curso.getNome());
        }
        System.out.print("Curso: ");
        String cursoNome = scanner.nextLine();

        // FACTORY PATTERN
        Aluno aluno = EntityFactory.createAluno(getNextAlunoId(), nome, email, telefone, matricula, cursoNome);
        alunoRepo.add(aluno);
        alunoRepo.saveToFile();

        // OBSERVER PATTERN - Notificação
        gerenciadorNotificacoes.notificarCadastroAluno(nome);

        // Gerar primeira mensalidade
        Curso cursoObj = buscarCursoPorNome(cursoNome);
        if (cursoObj != null) {
            // FACTORY PATTERN
            Mensalidade mensalidade = EntityFactory.createMensalidade(
                    getNextMensalidadeId(), aluno.getId(), cursoObj.getValorMensalidade(), "JANEIRO/2024", "10/01/2024"
            );
            mensalidadeRepo.add(mensalidade);
            mensalidadeRepo.saveToFile();
        }

        System.out.println("✅ Aluno cadastrado com sucesso! ID: " + aluno.getId());
    }

    public void editarAluno() {
        System.out.print("ID do aluno a editar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Aluno aluno = buscarAlunoPorId(id);
        if (aluno != null) {
            System.out.print("Novo nome (" + aluno.getNome() + "): ");
            String nome = scanner.nextLine();
            if (!nome.isEmpty()) aluno.setNome(nome);

            System.out.print("Novo email (" + aluno.getEmail() + "): ");
            String email = scanner.nextLine();
            if (!email.isEmpty()) aluno.setEmail(email);

            System.out.print("Novo telefone (" + aluno.getTelefone() + "): ");
            String telefone = scanner.nextLine();
            if (!telefone.isEmpty()) aluno.setTelefone(telefone);

            System.out.print("Novo curso (" + aluno.getCurso() + "): ");
            String curso = scanner.nextLine();
            if (!curso.isEmpty()) aluno.setCurso(curso);

            alunoRepo.saveToFile();
            System.out.println("✅ Aluno atualizado com sucesso!");
        } else {
            System.out.println("❌ Aluno não encontrado!");
        }
    }

    public void removerAluno() {
        System.out.print("ID do aluno a remover: ");
        int id = scanner.nextInt();

        Aluno aluno = buscarAlunoPorId(id);
        if (aluno != null) {
            alunoRepo.remove(aluno);
            // Remove mensalidades do aluno
            mensalidadeRepo.getAll().removeIf(m -> m.getAlunoId() == id);
            // Remove de turmas
            for (Turma turma : turmaRepo.getAll()) {
                turma.desmatricularAluno(id);
            }

            alunoRepo.saveToFile();
            mensalidadeRepo.saveToFile();
            turmaRepo.saveToFile();
            System.out.println("✅ Aluno removido com sucesso!");
        } else {
            System.out.println("❌ Aluno não encontrado!");
        }
    }

    // ========== MÉTODOS DE FUNCIONÁRIO ==========
    public void listarFuncionarios() {
        System.out.println("\n=== LISTA DE FUNCIONÁRIOS ===");
        if (funcionarioRepo.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
        } else {
            for (Funcionario funcionario : funcionarioRepo.getAll()) {
                System.out.println(funcionario);
            }
        }
    }

    public void cadastrarFuncionario() {
        System.out.print("Nome do funcionário: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Cargo: ");
        String cargo = scanner.nextLine();
        System.out.print("Salário: ");
        double salario = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Departamento: ");
        String departamento = scanner.nextLine();

        // FACTORY PATTERN
        Funcionario funcionario = EntityFactory.createFuncionario(
                getNextFuncionarioId(), nome, email, telefone, cargo, salario, departamento
        );
        funcionarioRepo.add(funcionario);
        funcionarioRepo.saveToFile();

        // OBSERVER PATTERN - Notificação
        gerenciadorNotificacoes.notificarFuncionarioContratado(nome);

        System.out.println("✅ Funcionário contratado com sucesso! ID: " + funcionario.getId());
    }

    public void editarFuncionario() {
        System.out.print("ID do funcionário a editar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Funcionario funcionario = buscarFuncionarioPorId(id);
        if (funcionario != null) {
            System.out.print("Novo nome (" + funcionario.getNome() + "): ");
            String nome = scanner.nextLine();
            if (!nome.isEmpty()) funcionario.setNome(nome);

            System.out.print("Novo email (" + funcionario.getEmail() + "): ");
            String email = scanner.nextLine();
            if (!email.isEmpty()) funcionario.setEmail(email);

            System.out.print("Novo telefone (" + funcionario.getTelefone() + "): ");
            String telefone = scanner.nextLine();
            if (!telefone.isEmpty()) funcionario.setTelefone(telefone);

            System.out.print("Novo cargo (" + funcionario.getCargo() + "): ");
            String cargo = scanner.nextLine();
            if (!cargo.isEmpty()) funcionario.setCargo(cargo);

            System.out.print("Novo salário (" + funcionario.getSalario() + "): ");
            String salarioStr = scanner.nextLine();
            if (!salarioStr.isEmpty()) funcionario.setSalario(Double.parseDouble(salarioStr));

            System.out.print("Novo departamento (" + funcionario.getDepartamento() + "): ");
            String departamento = scanner.nextLine();
            if (!departamento.isEmpty()) funcionario.setDepartamento(departamento);

            funcionarioRepo.saveToFile();
            System.out.println("✅ Funcionário atualizado com sucesso!");
        } else {
            System.out.println("❌ Funcionário não encontrado!");
        }
    }

    public void removerFuncionario() {
        System.out.print("ID do funcionário a remover: ");
        int id = scanner.nextInt();

        Funcionario funcionario = buscarFuncionarioPorId(id);
        if (funcionario != null) {
            funcionarioRepo.remove(funcionario);
            funcionarioRepo.saveToFile();
            System.out.println("✅ Funcionário removido com sucesso!");
        } else {
            System.out.println("❌ Funcionário não encontrado!");
        }
    }

    // ========== MÉTODOS DE MENSALIDADE ==========
    public void listarMensalidades() {
        System.out.println("\n=== LISTA DE MENSALIDADES ===");
        if (mensalidadeRepo.isEmpty()) {
            System.out.println("Nenhuma mensalidade cadastrada.");
        } else {
            for (Mensalidade mensalidade : mensalidadeRepo.getAll()) {
                System.out.println(mensalidade);
            }
        }
    }

    public void gerarMensalidade() {
        System.out.print("ID do aluno: ");
        int alunoId = scanner.nextInt();
        scanner.nextLine();

        Aluno aluno = buscarAlunoPorId(alunoId);
        if (aluno == null) {
            System.out.println("❌ Aluno não encontrado!");
            return;
        }

        System.out.print("Valor base: R$ ");
        double valorBase = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Mês/Ano (ex: JANEIRO/2024): ");
        String mes = scanner.nextLine();
        System.out.print("Data vencimento (dd/mm/aaaa): ");
        String vencimento = scanner.nextLine();

        // OFERECER ESTRATÉGIAS NO CADASTRO
        System.out.println("\n💡 Estratégia de Cobrança:");
        System.out.println("1 - Valor Completo");
        System.out.println("2 - Com Bolsa de 10%");
        System.out.println("3 - Com Bolsa de 20%");
        System.out.println("4 - Desconto Familiar");
        System.out.print("Escolha: ");
        int estrategiaOpcao = scanner.nextInt();
        scanner.nextLine();

        CalculoMensalidadeStrategy estrategia;
        switch (estrategiaOpcao) {
            case 2: estrategia = EntityFactory.getEstrategiaBolsa10(); break;
            case 3: estrategia = EntityFactory.getEstrategiaBolsa20(); break;
            case 4: estrategia = EntityFactory.getEstrategiaFamiliar(); break;
            default: estrategia = EntityFactory.getEstrategiaCompleta(); break;
        }

        // FACTORY + STRATEGY
        Mensalidade mensalidade = EntityFactory.createMensalidade(
                getNextMensalidadeId(), alunoId, valorBase, mes, vencimento, estrategia
        );

        mensalidadeRepo.add(mensalidade);
        mensalidadeRepo.saveToFile();

        System.out.println("✅ Mensalidade gerada!");
        System.out.println("💰 Valor Final: R$ " + mensalidade.getValorFinal());
        System.out.println("🎁 " + mensalidade.getDescricaoDesconto());
    }

    public void pagarMensalidade() {
        System.out.print("ID da mensalidade a pagar: ");
        int id = scanner.nextInt();

        Mensalidade mensalidade = buscarMensalidadePorId(id);
        if (mensalidade != null) {
            if (!mensalidade.isPaga()) {
                mensalidade.setPaga(true);
                Aluno aluno = buscarAlunoPorId(mensalidade.getAlunoId());
                if (aluno != null) {
                    aluno.setMensalidadePaga(true);
                    // OBSERVER PATTERN - Notificação
                    gerenciadorNotificacoes.notificarMensalidadePaga(aluno.getNome(), mensalidade.getMesReferencia());
                }
                mensalidadeRepo.saveToFile();
                alunoRepo.saveToFile();
                System.out.println("✅ Mensalidade paga com sucesso!");
            } else {
                System.out.println("ℹ️  Mensalidade já está paga!");
            }
        } else {
            System.out.println("❌ Mensalidade não encontrada!");
        }
    }

    public void removerMensalidade() {
        System.out.print("ID da mensalidade a remover: ");
        int id = scanner.nextInt();

        Mensalidade mensalidade = buscarMensalidadePorId(id);
        if (mensalidade != null) {
            mensalidadeRepo.remove(mensalidade);
            mensalidadeRepo.saveToFile();
            System.out.println("✅ Mensalidade removida com sucesso!");
        } else {
            System.out.println("❌ Mensalidade não encontrada!");
        }
    }

    // ========== MÉTODOS DE CURSO ==========
    public void listarCursos() {
        System.out.println("\n=== LISTA DE CURSOS ===");
        if (cursoRepo.isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
        } else {
            for (Curso curso : cursoRepo.getAll()) {
                System.out.println(curso);
            }
        }
    }

    public void cadastrarCurso() {
        System.out.print("Nome do curso: ");
        String nome = scanner.nextLine();
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Duração (meses): ");
        int duracao = scanner.nextInt();
        System.out.print("Valor mensalidade: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Coordenador: ");
        String coordenador = scanner.nextLine();
        System.out.print("Vagas disponíveis: ");
        int vagas = scanner.nextInt();
        scanner.nextLine();

        // FACTORY PATTERN
        Curso curso = EntityFactory.createCurso(
                getNextCursoId(), nome, codigo, duracao, valor, coordenador, vagas
        );
        cursoRepo.add(curso);
        cursoRepo.saveToFile();
        System.out.println("✅ Curso cadastrado com sucesso! ID: " + curso.getId());
    }

    public void editarCurso() {
        System.out.print("ID do curso a editar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Curso curso = buscarCursoPorId(id);
        if (curso != null) {
            System.out.print("Novo nome (" + curso.getNome() + "): ");
            String nome = scanner.nextLine();
            if (!nome.isEmpty()) curso.setNome(nome);

            System.out.print("Novo valor mensalidade (" + curso.getValorMensalidade() + "): ");
            String valorStr = scanner.nextLine();
            if (!valorStr.isEmpty()) curso.setValorMensalidade(Double.parseDouble(valorStr));

            System.out.print("Novo coordenador (" + curso.getCoordenador() + "): ");
            String coordenador = scanner.nextLine();
            if (!coordenador.isEmpty()) curso.setCoordenador(coordenador);

            System.out.print("Novas vagas (" + curso.getVagasDisponiveis() + "): ");
            String vagasStr = scanner.nextLine();
            if (!vagasStr.isEmpty()) curso.setVagasDisponiveis(Integer.parseInt(vagasStr));

            cursoRepo.saveToFile();
            System.out.println("✅ Curso atualizado com sucesso!");
        } else {
            System.out.println("❌ Curso não encontrado!");
        }
    }

    public void removerCurso() {
        System.out.print("ID do curso a remover: ");
        int id = scanner.nextInt();

        Curso curso = buscarCursoPorId(id);
        if (curso != null) {
            cursoRepo.remove(curso);
            cursoRepo.saveToFile();
            System.out.println("✅ Curso removido com sucesso!");
        } else {
            System.out.println("❌ Curso não encontrado!");
        }
    }

    // ========== MÉTODOS DE DISCIPLINA ==========
    public void listarDisciplinas() {
        System.out.println("\n=== LISTA DE DISCIPLINAS ===");
        if (disciplinaRepo.isEmpty()) {
            System.out.println("Nenhuma disciplina cadastrada.");
        } else {
            for (Disciplina disciplina : disciplinaRepo.getAll()) {
                System.out.println(disciplina);
            }
        }
    }

    public void cadastrarDisciplina() {
        System.out.print("Nome da disciplina: ");
        String nome = scanner.nextLine();
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Carga horária (horas): ");
        int cargaHoraria = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Professor responsável: ");
        String professor = scanner.nextLine();
        System.out.print("Curso associado: ");
        String curso = scanner.nextLine();

        // FACTORY PATTERN
        Disciplina disciplina = EntityFactory.createDisciplina(
                getNextDisciplinaId(), nome, codigo, cargaHoraria, professor, curso
        );
        disciplinaRepo.add(disciplina);
        disciplinaRepo.saveToFile();
        System.out.println("✅ Disciplina cadastrada com sucesso! ID: " + disciplina.getId());
    }

    public void editarDisciplina() {
        System.out.print("ID da disciplina a editar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Disciplina disciplina = buscarDisciplinaPorId(id);
        if (disciplina != null) {
            System.out.print("Novo nome (" + disciplina.getNome() + "): ");
            String nome = scanner.nextLine();
            if (!nome.isEmpty()) disciplina.setNome(nome);

            System.out.print("Novo código (" + disciplina.getCodigo() + "): ");
            String codigo = scanner.nextLine();
            if (!codigo.isEmpty()) disciplina.setCodigo(codigo);

            System.out.print("Nova carga horária (" + disciplina.getCargaHoraria() + "): ");
            String cargaStr = scanner.nextLine();
            if (!cargaStr.isEmpty()) disciplina.setCargaHoraria(Integer.parseInt(cargaStr));

            System.out.print("Novo professor (" + disciplina.getProfessorResponsavel() + "): ");
            String professor = scanner.nextLine();
            if (!professor.isEmpty()) disciplina.setProfessorResponsavel(professor);

            System.out.print("Novo curso (" + disciplina.getCursoAssociado() + "): ");
            String curso = scanner.nextLine();
            if (!curso.isEmpty()) disciplina.setCursoAssociado(curso);

            disciplinaRepo.saveToFile();
            System.out.println("✅ Disciplina atualizada com sucesso!");
        } else {
            System.out.println("❌ Disciplina não encontrada!");
        }
    }

    public void removerDisciplina() {
        System.out.print("ID da disciplina a remover: ");
        int id = scanner.nextInt();

        Disciplina disciplina = buscarDisciplinaPorId(id);
        if (disciplina != null) {
            disciplinaRepo.remove(disciplina);
            disciplinaRepo.saveToFile();
            System.out.println("✅ Disciplina removida com sucesso!");
        } else {
            System.out.println("❌ Disciplina não encontrada!");
        }
    }

    // ========== MÉTODOS DE TURMA ==========
    public void listarTurmas() {
        System.out.println("\n=== LISTA DE TURMAS ===");
        if (turmaRepo.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
        } else {
            for (Turma turma : turmaRepo.getAll()) {
                System.out.println(turma);
            }
        }
    }

    public void criarTurma() {
        System.out.print("Código da turma: ");
        String codigo = scanner.nextLine();
        System.out.print("Disciplina: ");
        String disciplina = scanner.nextLine();
        System.out.print("Professor: ");
        String professor = scanner.nextLine();
        System.out.print("Horário: ");
        String horario = scanner.nextLine();
        System.out.print("Capacidade máxima: ");
        int capacidade = scanner.nextInt();
        scanner.nextLine();

        // FACTORY PATTERN
        Turma turma = EntityFactory.createTurma(
                getNextTurmaId(), codigo, disciplina, professor, horario, capacidade
        );
        turmaRepo.add(turma);
        turmaRepo.saveToFile();

        // OBSERVER PATTERN - Notificação
        gerenciadorNotificacoes.notificarTurmaCriada(codigo);

        System.out.println("✅ Turma criada com sucesso! ID: " + turma.getId());
    }

    public void editarTurma() {
        System.out.print("ID da turma a editar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Turma turma = buscarTurmaPorId(id);
        if (turma != null) {
            System.out.print("Novo código (" + turma.getCodigoTurma() + "): ");
            String codigo = scanner.nextLine();

            System.out.print("Nova disciplina (" + turma.getDisciplina() + "): ");
            String disciplina = scanner.nextLine();

            System.out.print("Novo professor (" + turma.getProfessor() + "): ");
            String professor = scanner.nextLine();

            System.out.print("Novo horário (" + turma.getHorario() + "): ");
            String horario = scanner.nextLine();

            System.out.print("Nova capacidade (" + turma.getCapacidadeMaxima() + "): ");
            int capacidade = scanner.nextInt();
            scanner.nextLine();

            // Remove a turma antiga e adiciona a nova
            turmaRepo.remove(turma);
            // FACTORY PATTERN
            Turma novaTurma = EntityFactory.createTurma(id, codigo, disciplina, professor, horario, capacidade);
            // Copia os alunos matriculados
            for (int alunoId : turma.getAlunosMatriculados()) {
                novaTurma.matricularAluno(alunoId);
            }
            turmaRepo.add(novaTurma);

            turmaRepo.saveToFile();
            System.out.println("✅ Turma atualizada com sucesso!");
        } else {
            System.out.println("❌ Turma não encontrada!");
        }
    }

    public void removerTurma() {
        System.out.print("ID da turma a remover: ");
        int id = scanner.nextInt();

        Turma turma = buscarTurmaPorId(id);
        if (turma != null) {
            turmaRepo.remove(turma);
            turmaRepo.saveToFile();
            System.out.println("✅ Turma removida com sucesso!");
        } else {
            System.out.println("❌ Turma não encontrada!");
        }
    }

    public void matricularAlunoEmTurma() {
        System.out.print("ID do aluno: ");
        int alunoId = scanner.nextInt();
        System.out.print("ID da turma: ");
        int turmaId = scanner.nextInt();

        Aluno aluno = buscarAlunoPorId(alunoId);
        Turma turma = buscarTurmaPorId(turmaId);

        if (aluno != null && turma != null) {
            if (turma.matricularAluno(alunoId)) {
                aluno.matricularEmTurma(turmaId);
                turmaRepo.saveToFile();
                alunoRepo.saveToFile();
                System.out.println("✅ Aluno matriculado na turma com sucesso!");
            } else {
                System.out.println("❌ Não foi possível matricular - turma lotada ou aluno já matriculado!");
            }
        } else {
            System.out.println("❌ Aluno ou turma não encontrados!");
        }
    }

    public void desmatricularAlunoDeTurma() {
        System.out.print("ID do aluno: ");
        int alunoId = scanner.nextInt();
        System.out.print("ID da turma: ");
        int turmaId = scanner.nextInt();

        Aluno aluno = buscarAlunoPorId(alunoId);
        Turma turma = buscarTurmaPorId(turmaId);

        if (aluno != null && turma != null) {
            if (turma.desmatricularAluno(alunoId)) {
                aluno.desmatricularDeTurma(turmaId);
                turmaRepo.saveToFile();
                alunoRepo.saveToFile();
                System.out.println("✅ Aluno desmatriculado da turma com sucesso!");
            } else {
                System.out.println("❌ Aluno não estava matriculado nesta turma!");
            }
        } else {
            System.out.println("❌ Aluno ou turma não encontrados!");
        }
    }

    // ========== MÉTODOS AUXILIARES DE BUSCA ==========
    private Aluno buscarAlunoPorId(int id) {
        for (Aluno aluno : alunoRepo.getAll()) {
            if (aluno.getId() == id) return aluno;
        }
        return null;
    }

    private Funcionario buscarFuncionarioPorId(int id) {
        for (Funcionario funcionario : funcionarioRepo.getAll()) {
            if (funcionario.getId() == id) return funcionario;
        }
        return null;
    }

    private Mensalidade buscarMensalidadePorId(int id) {
        for (Mensalidade mensalidade : mensalidadeRepo.getAll()) {
            if (mensalidade.getId() == id) return mensalidade;
        }
        return null;
    }

    private Disciplina buscarDisciplinaPorId(int id) {
        for (Disciplina disciplina : disciplinaRepo.getAll()) {
            if (disciplina.getId() == id) return disciplina;
        }
        return null;
    }

    private Turma buscarTurmaPorId(int id) {
        for (Turma turma : turmaRepo.getAll()) {
            if (turma.getId() == id) return turma;
        }
        return null;
    }

    private Curso buscarCursoPorId(int id) {
        for (Curso curso : cursoRepo.getAll()) {
            if (curso.getId() == id) return curso;
        }
        return null;
    }

    private Curso buscarCursoPorNome(String nome) {
        for (Curso curso : cursoRepo.getAll()) {
            if (curso.getNome().equalsIgnoreCase(nome)) return curso;
        }
        return null;
    }

    // ========== MÉTODO MAIN ==========
    public static void main(String[] args) {
        GestaoEscolar sistema = new GestaoEscolar();
        sistema.iniciarSistema();
    }
}