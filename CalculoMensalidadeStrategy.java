public interface CalculoMensalidadeStrategy {
    double calcularValor(double valorBase);
    String getTipoDesconto();
    String getDescricao();
}