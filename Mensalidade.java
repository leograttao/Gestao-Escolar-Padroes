import java.util.ArrayList;
import java.util.List;

public class Mensalidade {
    private int id;
    private int alunoId;
    private double valorBase;
    private double valorFinal;
    private String mesReferencia;
    private boolean paga;
    private String dataVencimento;
    private String tipoDesconto;
    private String descricaoDesconto;

    // Construtor com estratégia
    public Mensalidade(int id, int alunoId, double valorBase, String mesReferencia,
                       String dataVencimento, CalculoMensalidadeStrategy estrategia) {
        this.id = id;
        this.alunoId = alunoId;
        this.valorBase = valorBase;
        this.mesReferencia = mesReferencia;
        this.dataVencimento = dataVencimento;
        this.paga = false;

        // Aplica estratégia
        this.valorFinal = estrategia.calcularValor(valorBase);
        this.tipoDesconto = estrategia.getTipoDesconto();
        this.descricaoDesconto = estrategia.getDescricao();
    }

    // Construtor compatível (para manter funcionamento atual)
    public Mensalidade(int id, int alunoId, double valor, String mesReferencia, String dataVencimento) {
        this(id, alunoId, valor, mesReferencia, dataVencimento, new MensalidadeCompleta());
    }

    // Getters
    public int getId() { return id; }
    public int getAlunoId() { return alunoId; }
    public double getValorBase() { return valorBase; }
    public double getValorFinal() { return valorFinal; }
    public String getMesReferencia() { return mesReferencia; }
    public boolean isPaga() { return paga; }
    public String getDataVencimento() { return dataVencimento; }
    public String getTipoDesconto() { return tipoDesconto; }
    public String getDescricaoDesconto() { return descricaoDesconto; }

    // Para compatibilidade - retorna valorFinal
    public double getValor() { return valorFinal; }

    public void setPaga(boolean paga) { this.paga = paga; }
    public void setValor(double valor) {
        this.valorBase = valor;
        this.valorFinal = valor;
    }

    public String toFileString() {
        return id + ";" + alunoId + ";" + valorBase + ";" + valorFinal + ";" +
                mesReferencia + ";" + paga + ";" + dataVencimento + ";" +
                tipoDesconto + ";" + descricaoDesconto;
    }

    public static Mensalidade fromFileString(String linha) {
        String[] partes = linha.split(";");

        // Compatibilidade: arquivos antigos têm 7 partes, novos têm 9
        if (partes.length == 7) {
            // Arquivo antigo - criar com estratégia completa
            Mensalidade mensalidade = new Mensalidade(
                    Integer.parseInt(partes[0]),
                    Integer.parseInt(partes[1]),
                    Double.parseDouble(partes[2]),
                    partes[3],
                    partes[5]
            );
            mensalidade.setPaga(Boolean.parseBoolean(partes[4]));
            return mensalidade;
        } else {
            // Novo formato com estratégia
            Mensalidade mensalidade = new Mensalidade(
                    Integer.parseInt(partes[0]),
                    Integer.parseInt(partes[1]),
                    Double.parseDouble(partes[2]),
                    partes[4],
                    partes[6],
                    criarEstrategiaFromTipo(partes[7], partes[8])
            );
            mensalidade.valorFinal = Double.parseDouble(partes[3]);
            mensalidade.setPaga(Boolean.parseBoolean(partes[5]));
            return mensalidade;
        }
    }

    private static CalculoMensalidadeStrategy criarEstrategiaFromTipo(String tipo, String descricao) {
        if (tipo.startsWith("BOLSA_")) {
            if (tipo.contains("10%")) return new MensalidadeComBolsa(10);
            if (tipo.contains("20%")) return new MensalidadeComBolsa(20);
            if (tipo.contains("50%")) return new MensalidadeComBolsa(50);
        } else if (tipo.equals("FAMILIAR")) {
            return new MensalidadeFamiliar();
        }
        return new MensalidadeCompleta();
    }

    @Override
    public String toString() {
        return id + " | Aluno ID: " + alunoId + " | Base: R$ " + valorBase +
                " | Final: R$ " + valorFinal + " | " + mesReferencia +
                " | " + (paga ? "PAGA" : "PENDENTE") + " | Venc: " + dataVencimento +
                " | " + descricaoDesconto;
    }
}