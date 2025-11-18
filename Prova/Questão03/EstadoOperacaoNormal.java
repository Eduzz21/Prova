package Prova.Questao01.Questão03;

public class EstadoOperacaoNormal implements EstadoUsina {

    @Override
    public void verificarTransicoes(UsinaContexto contexto) {

        // Regra: OPERACAO_NORMAL → ALERTA_AMARELO se temperatura > 300°C
        if (contexto.getTemperatura() > 300) {
            contexto.setEstado(new EstadoAlertaAmarelo());
        }
    }

    @Override
    public String getNome() {
        return "OPERACAO_NORMAL";
    }
}
