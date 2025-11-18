package Prova.Questao01.Questão04;

public class ResultadoValidacao {
    private boolean sucesso;
    private String mensagem;

    public ResultadoValidacao(boolean sucesso, String mensagem) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
    }

    // Getters (simplificados)
    public boolean isSucesso() { return sucesso; }
    public String getMensagem() { return mensagem; }
}