package Prova.Questao01.Questão03;

public class EstadoEmergencia implements EstadoUsina {

    @Override
    public void verificarTransicoes(UsinaContexto contexto) {
        // EMERGENCIA não volta. Evita transições circulares.
        System.out.println("EMERGENCIA — nenhuma transicao permitida.");
    }

    @Override
    public String getNome() {
        
        return "EMERGENCIA";
    }
}
