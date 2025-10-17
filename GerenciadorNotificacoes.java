import java.util.ArrayList;
import java.util.List;

public class GerenciadorNotificacoes implements Sujeito {
    private List<Observador> observadores = new ArrayList<>();

    @Override
    public void adicionarObservador(Observador observador) {
        observadores.add(observador);
    }

    @Override
    public void removerObservador(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(String mensagem) {
        for (Observador observador : observadores) {
            observador.atualizar(mensagem);
        }
    }

    public void notificarCadastroAluno(String nomeAluno) {
        notificarObservadores("🎓 Novo aluno cadastrado: " + nomeAluno);
    }

    public void notificarMensalidadePaga(String nomeAluno, String mes) {
        notificarObservadores("💰 Mensalidade paga: " + nomeAluno + " - " + mes);
    }

    public void notificarTurmaCriada(String codigoTurma) {
        notificarObservadores("📚 Nova turma criada: " + codigoTurma);
    }

    public void notificarFuncionarioContratado(String nomeFuncionario) {
        notificarObservadores("👥 Novo funcionário contratado: " + nomeFuncionario);
    }
}