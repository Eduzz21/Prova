package Prova.Questao01.Questão03;

public class EstadoDesligada implements EstadoUsina {

    @Override
    public void verificarTransicoes(UsinaContexto contexto) {
        // Para simplificar, se temperatura subir, assume operação normal.
        if (contexto.getTemperatura() > 50) {
            contexto.setEstado(new EstadoOperacaoNormal());
        }
    }

    @Override
    public String getNome() {
        return "DESLIGADA";
    }
}
