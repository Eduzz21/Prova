package Prova.Questao01;

public class AlgoritmoExpectedShortfall implements AlgoritmoRisco {
    @Override
    public double calcular(ContextoRisco contexto) {
        System.out.println("Executando Expected Shortfall... (dummy)");
        return contexto.valorPortfolio * 0.08;
    }
}