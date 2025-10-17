public class Disciplina {
    private int id;
    private String nome;
    private String codigo;
    private int cargaHoraria;
    private String professorResponsavel;
    private String cursoAssociado;

    public Disciplina(int id, String nome, String codigo, int cargaHoraria, String professorResponsavel, String cursoAssociado) {
        this.id = id;
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
        this.professorResponsavel = professorResponsavel;
        this.cursoAssociado = cursoAssociado;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCodigo() { return codigo; }
    public int getCargaHoraria() { return cargaHoraria; }
    public String getProfessorResponsavel() { return professorResponsavel; }
    public String getCursoAssociado() { return cursoAssociado; }

    public void setNome(String nome) { this.nome = nome; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setCargaHoraria(int cargaHoraria) { this.cargaHoraria = cargaHoraria; }
    public void setProfessorResponsavel(String professorResponsavel) { this.professorResponsavel = professorResponsavel; }
    public void setCursoAssociado(String cursoAssociado) { this.cursoAssociado = cursoAssociado; }

    public String toFileString() {
        return id + ";" + nome + ";" + codigo + ";" + cargaHoraria + ";" +
                professorResponsavel + ";" + cursoAssociado;
    }

    public static Disciplina fromFileString(String linha) {
        String[] partes = linha.split(";");
        return new Disciplina(
                Integer.parseInt(partes[0]), partes[1], partes[2],
                Integer.parseInt(partes[3]), partes[4], partes[5]
        );
    }

    @Override
    public String toString() {
        return id + " | " + nome + " | " + codigo + " | " + cargaHoraria + "h | Prof: " +
                professorResponsavel + " | Curso: " + cursoAssociado;
    }
}