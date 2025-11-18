package Prova.Questao01.Questão03;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        UsinaContexto usina = new UsinaContexto();

        System.out.println("Estado inicial: " + usina.getEstadoAtual());

        // Temperatura sobe → vai para OPERACAO_NORMAL
        usina.setParametros(150, 50, 10);
        usina.atualizarEstado();

        // Atinge nível amarelo
        usina.setParametros(350, 60, 10);
        usina.atualizarEstado();

        // Manter >400°C por 30 segundos para ir ao vermelho
        usina.setParametros(450, 60, 10);

        System.out.println("Aguardando 30s para transicao para ALERTA_VERMELHO...");
        Thread.sleep(30000);
        usina.atualizarEstado();

        // Falha no resfriamento → EMERGENCIA
        usina.setFalhaResfriamento(true);

        usina.atualizarEstado();

        // Tenta mudar, mas EMERGENCIA não permite
        usina.setParametros(100, 20, 5);
        usina.atualizarEstado();

        // Ativando modo manutenção (testar bloqueio de estados)
        System.out.println("Ativando modo manutencao...");
        usina.ativarModoManutencao();
        usina.atualizarEstado();
    }
}
