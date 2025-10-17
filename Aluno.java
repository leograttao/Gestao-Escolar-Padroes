import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String matricula;
    private String curso;
    private boolean mensalidadePaga;
    private List<Integer> turmasMatriculadas;

    public Aluno(int id, String nome, String email, String telefone, String matricula, String curso) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.matricula = matricula;
        this.curso = curso;
        this.mensalidadePaga = false;
        this.turmasMatriculadas = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public String getMatricula() { return matricula; }
    public String getCurso() { return curso; }
    public boolean isMensalidadePaga() { return mensalidadePaga; }
    public List<Integer> getTurmasMatriculadas() { return new ArrayList<>(turmasMatriculadas); }

    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setCurso(String curso) { this.curso = curso; }
    public void setMensalidadePaga(boolean mensalidadePaga) { this.mensalidadePaga = mensalidadePaga; }

    public void matricularEmTurma(int turmaId) {
        if (!turmasMatriculadas.contains(turmaId)) {
            turmasMatriculadas.add(turmaId);
        }
    }

    public void desmatricularDeTurma(int turmaId) {
        turmasMatriculadas.remove(Integer.valueOf(turmaId));
    }

    public String toFileString() {
        return id + ";" + nome + ";" + email + ";" + telefone + ";" +
                matricula + ";" + curso + ";" + mensalidadePaga + ";" +
                turmasMatriculadas.toString().replace("[", "").replace("]", "").replace(" ", "");
    }

    public static Aluno fromFileString(String linha) {
        String[] partes = linha.split(";");
        Aluno aluno = new Aluno(
                Integer.parseInt(partes[0]), partes[1], partes[2], partes[3], partes[4], partes[5]
        );
        aluno.setMensalidadePaga(Boolean.parseBoolean(partes[6]));

        if (partes.length > 7 && !partes[7].isEmpty()) {
            String[] turmas = partes[7].split(",");
            for (String turmaId : turmas) {
                aluno.matricularEmTurma(Integer.parseInt(turmaId));
            }
        }
        return aluno;
    }

    @Override
    public String toString() {
        return id + " | " + nome + " | " + email + " | " + telefone + " | " +
                matricula + " | " + curso + " | Mensalidade: " + (mensalidadePaga ? "PAGA" : "PENDENTE");
    }
}