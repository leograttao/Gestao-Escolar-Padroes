public class EntityFactory {

    public static Aluno createAluno(int id, String nome, String email, String telefone,
                                    String matricula, String curso) {
        return new Aluno(id, nome, email, telefone, matricula, curso);
    }

    public static Funcionario createFuncionario(int id, String nome, String email, String telefone,
                                                String cargo, double salario, String departamento) {
        return new Funcionario(id, nome, email, telefone, cargo, salario, departamento);
    }

    public static Mensalidade createMensalidade(int id, int alunoId, double valor,
                                                String mesReferencia, String dataVencimento) {
        return new Mensalidade(id, alunoId, valor, mesReferencia, dataVencimento);
    }

    public static Curso createCurso(int id, String nome, String codigo, int duracao,
                                    double valor, String coordenador, int vagas) {
        return new Curso(id, nome, codigo, duracao, valor, coordenador, vagas);
    }

    public static Disciplina createDisciplina(int id, String nome, String codigo, int cargaHoraria,
                                              String professor, String curso) {
        return new Disciplina(id, nome, codigo, cargaHoraria, professor, curso);
    }

    public static Turma createTurma(int id, String codigo, String disciplina, String professor,
                                    String horario, int capacidade) {
        return new Turma(id, codigo, disciplina, professor, horario, capacidade);
    }
}