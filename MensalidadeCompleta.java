public class MensalidadeCompleta implements CalculoMensalidadeStrategy {
    @Override
    public double calcularValor(double valorBase) {
        return valorBase;
    }

    @Override
    public String getTipoDesconto() {
        return "COMPLETA";
    }

    @Override
    public String getDescricao() {
        return "Mensalidade sem desconto";
    }
}