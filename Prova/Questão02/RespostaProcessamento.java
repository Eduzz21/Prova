package Prova.Questao01.Questão02;





// Classe de resposta que representa o padrão atualizado.
// O Adapter converterá a resposta antiga (do legado) para este formato.
public class RespostaProcessamento {
    private boolean sucesso;
    private String mensagem;

    public RespostaProcessamento(boolean sucesso, String mensagem) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public String getMensagem() {
        return mensagem;
    }
}
