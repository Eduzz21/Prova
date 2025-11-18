package Prova.Questao01;

public class AlgoritmoStressTest implements AlgoritmoRisco {
    @Override
    public double calcular(ContextoRisco contexto) {
        System.out.println("Executando Stress Test... (dummy)");
        return contexto.valorPortfolio * 0.15;
    }
}

