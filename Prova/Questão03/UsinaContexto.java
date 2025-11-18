package Prova.Questao01.Questão03;

// Classe que armazena o estado atual da usina e os parâmetros do sistema.
// O contexto delega ao estado atual a responsabilidade pelas transições,
// seguindo o padrão State.
public class UsinaContexto {

    private EstadoUsina estadoAtual;

    // Parâmetros monitorados
    private double temperatura;
    private double pressao;
    private double radiacao;
    private boolean falhaResfriamento;
    private boolean modoManutencao;

    public UsinaContexto() {
        // Estado inicial é DESLIGADA
        this.estadoAtual = new EstadoDesligada();
    }

    public void setParametros(double temperatura, double pressao, double radiacao) {
        this.temperatura = temperatura;
        this.pressao = pressao;
        this.radiacao = radiacao;
    }

    public void setFalhaResfriamento(boolean falha) {
        this.falhaResfriamento = falha;
    }

    public void ativarModoManutencao() {
        this.modoManutencao = true;
    }

    public void desativarModoManutencao() {
        this.modoManutencao = false;
    }

    public boolean isModoManutencao() {
        return modoManutencao;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public boolean isFalhaResfriamento() {
        return falhaResfriamento;
    }

    public void setEstado(EstadoUsina novoEstado) {
        System.out.println("Transicao para: " + novoEstado.getNome());
        this.estadoAtual = novoEstado;
    }

    public void atualizarEstado() {
        // Se estiver em manutenção, nenhum estado pode assumir o controle normal.
        if (modoManutencao) {
            System.out.println("Modo manutencao ativo — transicoes normais suspensas.");
            return;
        }
        estadoAtual.verificarTransicoes(this);
    }

    public String getEstadoAtual() {
        return estadoAtual.getNome();
    }
}
