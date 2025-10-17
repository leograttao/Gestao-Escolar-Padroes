public class Mensalidade {
    private int id;
    private int alunoId;
    private double valor;
    private String mesReferencia;
    private boolean paga;
    private String dataVencimento;

    public Mensalidade(int id, int alunoId, double valor, String mesReferencia, String dataVencimento) {
        this.id = id;
        this.alunoId = alunoId;
        this.valor = valor;
        this.mesReferencia = mesReferencia;
        this.paga = false;
        this.dataVencimento = dataVencimento;
    }

    public int getId() { return id; }
    public int getAlunoId() { return alunoId; }
    public double getValor() { return valor; }
    public String getMesReferencia() { return mesReferencia; }
    public boolean isPaga() { return paga; }
    public String getDataVencimento() { return dataVencimento; }

    public void setPaga(boolean paga) { this.paga = paga; }
    public void setValor(double valor) { this.valor = valor; }

    public String toFileString() {
        return id + ";" + alunoId + ";" + valor + ";" +
                mesReferencia + ";" + paga + ";" + dataVencimento;
    }

    public static Mensalidade fromFileString(String linha) {
        String[] partes = linha.split(";");
        Mensalidade mensalidade = new Mensalidade(
                Integer.parseInt(partes[0]), Integer.parseInt(partes[1]),
                Double.parseDouble(partes[2]), partes[3], partes[5]
        );
        mensalidade.setPaga(Boolean.parseBoolean(partes[4]));
        return mensalidade;
    }

    @Override
    public String toString() {
        return id + " | Aluno ID: " + alunoId + " | R$ " + valor + " | " + mesReferencia +
                " | " + (paga ? "PAGA" : "PENDENTE") + " | Venc: " + dataVencimento;
    }
}