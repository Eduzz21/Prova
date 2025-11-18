package Prova.Questao01.Questão03;

public class EstadoAlertaAmarelo implements EstadoUsina {

    private long inicioTemperaturaAlta = 0;

    @Override
    public void verificarTransicoes(UsinaContexto contexto) {

        // Se a temperatura estiver > 400°C, começamos a contar o tempo
        if (contexto.getTemperatura() > 400) {

            if (inicioTemperaturaAlta == 0)
                inicioTemperaturaAlta = System.currentTimeMillis();

            long tempo = System.currentTimeMillis() - inicioTemperaturaAlta;

            // Regra: AMARELO → VERMELHO após 30 segundos acima de 400°C
            if (tempo >= 30_000) {
                contexto.setEstado(new EstadoAlertaVermelho());
                return;
            }
        } else {
            
            // Reset se temperatura baixar
            inicioTemperaturaAlta = 0;
        }
    }

    @Override
    public String getNome() {
        return "ALERTA_AMARELO";
    }
}
