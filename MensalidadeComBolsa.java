public class MensalidadeComBolsa implements CalculoMensalidadeStrategy {
    private double percentualDesconto;

    public MensalidadeComBolsa(double percentualDesconto) {
        this.percentualDesconto = percentualDesconto;
    }

    @Override
    public double calcularValor(double valorBase) {
        return valorBase * (1 - percentualDesconto / 100);
    }

    @Override
    public String getTipoDesconto() {
        return "BOLSA_" + (int)percentualDesconto + "%";
    }

    @Override
    public String getDescricao() {
        return "Bolsa de " + percentualDesconto + "% de desconto";
    }
}