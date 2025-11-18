package Prova.Questao01.Questão03;


public class EstadoAlertaVermelho implements EstadoUsina {

    @Override
    public void verificarTransicoes(UsinaContexto contexto) {

        // Regra: ALERTA_VERMELHO → EMERGENCIA se resfriamento falhar
        if (contexto.isFalhaResfriamento()) {
            contexto.setEstado(new EstadoEmergencia());
        }
    }

    @Override
    public String getNome() {
        return "ALERTA_VERMELHO";
    }
}
