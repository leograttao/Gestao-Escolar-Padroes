import java.util.ArrayList;
import java.util.List;

public class Curso {
    private int id;
    private String nome;
    private String codigo;
    private int duracaoMeses;
    private double valorMensalidade;
    private String coordenador;
    private int vagasDisponiveis;
    private List<String> disciplinasObrigatorias;

    public Curso(int id, String nome, String codigo, int duracaoMeses, double valorMensalidade, String coordenador, int vagasDisponiveis) {
        this.id = id;
        this.nome = nome;
        this.codigo = codigo;
        this.duracaoMeses = duracaoMeses;
        this.valorMensalidade = valorMensalidade;
        this.coordenador = coordenador;
        this.vagasDisponiveis = vagasDisponiveis;
        this.disciplinasObrigatorias = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCodigo() { return codigo; }
    public int getDuracaoMeses() { return duracaoMeses; }
    public double getValorMensalidade() { return valorMensalidade; }
    public String getCoordenador() { return coordenador; }
    public int getVagasDisponiveis() { return vagasDisponiveis; }
    public List<String> getDisciplinasObrigatorias() { return new ArrayList<>(disciplinasObrigatorias); }

    public void setNome(String nome) { this.nome = nome; }
    public void setValorMensalidade(double valorMensalidade) { this.valorMensalidade = valorMensalidade; }
    public void setCoordenador(String coordenador) { this.coordenador = coordenador; }
    public void setVagasDisponiveis(int vagasDisponiveis) { this.vagasDisponiveis = vagasDisponiveis; }

    public String toFileString() {
        return id + ";" + nome + ";" + codigo + ";" + duracaoMeses + ";" +
                valorMensalidade + ";" + coordenador + ";" + vagasDisponiveis + ";" +
                String.join(",", disciplinasObrigatorias);
    }

    public static Curso fromFileString(String linha) {
        String[] partes = linha.split(";");
        Curso curso = new Curso(
                Integer.parseInt(partes[0]), partes[1], partes[2],
                Integer.parseInt(partes[3]), Double.parseDouble(partes[4]),
                partes[5], Integer.parseInt(partes[6])
        );

        if (partes.length > 7 && !partes[7].isEmpty()) {
            String[] disciplinas = partes[7].split(",");
            for (String disciplina : disciplinas) {
                // Método adicionarDisciplina precisa ser criado se necessário
            }
        }
        return curso;
    }

    @Override
    public String toString() {
        return id + " | " + nome + " | " + codigo + " | " + duracaoMeses + " meses | R$ " +
                valorMensalidade + " | Coord: " + coordenador + " | Vagas: " + vagasDisponiveis;
    }
}