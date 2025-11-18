package Prova.Questao01;


// ALGORITMOS CONCRETOS (STRATEGY)

public class AlgoritmoVaR implements AlgoritmoRisco {
    @Override
    public double calcular(ContextoRisco contexto) {
        System.out.println("Executando VaR... (dummy)");
        return contexto.valorPortfolio * 0.05;
    }
}