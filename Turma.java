import java.util.ArrayList;
import java.util.List;

public class Turma {
    private int id;
    private String codigoTurma;
    private String disciplina;
    private String professor;
    private String horario;
    private int capacidadeMaxima;
    private List<Integer> alunosMatriculados;

    public Turma(int id, String codigoTurma, String disciplina, String professor, String horario, int capacidadeMaxima) {
        this.id = id;
        this.codigoTurma = codigoTurma;
        this.disciplina = disciplina;
        this.professor = professor;
        this.horario = horario;
        this.capacidadeMaxima = capacidadeMaxima;
        this.alunosMatriculados = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getCodigoTurma() { return codigoTurma; }
    public String getDisciplina() { return disciplina; }
    public String getProfessor() { return professor; }
    public String getHorario() { return horario; }
    public int getCapacidadeMaxima() { return capacidadeMaxima; }
    public List<Integer> getAlunosMatriculados() { return new ArrayList<>(alunosMatriculados); }
    public int getVagasDisponiveis() { return capacidadeMaxima - alunosMatriculados.size(); }
    public boolean temVaga() { return alunosMatriculados.size() < capacidadeMaxima; }

    public boolean matricularAluno(int alunoId) {
        if (temVaga() && !alunosMatriculados.contains(alunoId)) {
            alunosMatriculados.add(alunoId);
            return true;
        }
        return false;
    }

    public boolean desmatricularAluno(int alunoId) {
        return alunosMatriculados.remove(Integer.valueOf(alunoId));
    }

    public String toFileString() {
        return id + ";" + codigoTurma + ";" + disciplina + ";" + professor + ";" +
                horario + ";" + capacidadeMaxima + ";" +
                alunosMatriculados.toString().replace("[", "").replace("]", "").replace(" ", "");
    }

    public static Turma fromFileString(String linha) {
        String[] partes = linha.split(";");
        Turma turma = new Turma(
                Integer.parseInt(partes[0]), partes[1], partes[2], partes[3],
                partes[4], Integer.parseInt(partes[5])
        );

        if (partes.length > 6 && !partes[6].isEmpty()) {
            String[] alunos = partes[6].split(",");
            for (String alunoId : alunos) {
                turma.matricularAluno(Integer.parseInt(alunoId));
            }
        }
        return turma;
    }

    @Override
    public String toString() {
        return id + " | " + codigoTurma + " | " + disciplina + " | Prof: " + professor +
                " | " + horario + " | " + alunosMatriculados.size() + "/" + capacidadeMaxima + " alunos";
    }
}