public class Funcionario {
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String cargo;
    private double salario;
    private String departamento;

    public Funcionario(int id, String nome, String email, String telefone, String cargo, double salario, String departamento) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cargo = cargo;
        this.salario = salario;
        this.departamento = departamento;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }
    public String getDepartamento() { return departamento; }

    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public void setSalario(double salario) { this.salario = salario; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String toFileString() {
        return id + ";" + nome + ";" + email + ";" + telefone + ";" +
                cargo + ";" + salario + ";" + departamento;
    }

    public static Funcionario fromFileString(String linha) {
        String[] partes = linha.split(";");
        return new Funcionario(
                Integer.parseInt(partes[0]), partes[1], partes[2], partes[3],
                partes[4], Double.parseDouble(partes[5]), partes[6]
        );
    }

    @Override
    public String toString() {
        return id + " | " + nome + " | " + email + " | " + telefone + " | " +
                cargo + " | " + departamento + " | R$ " + salario;
    }
}