public class MensalidadeFamiliar implements CalculoMensalidadeStrategy {
    @Override
    public double calcularValor(double valorBase) {
        return valorBase * 0.8; // 20% de desconto familiar
    }

    @Override
    public String getTipoDesconto() {
        return "FAMILIAR";
    }

    @Override
    public String getDescricao() {
        return "Desconto familiar (20%)";
    }
}