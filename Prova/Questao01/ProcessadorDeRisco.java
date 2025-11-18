package Prova.Questao01;

// PROCESSADOR DE RISCO (STRATEGY + OBSERVER)

import java.util.ArrayList;
import java.util.List;

public class ProcessadorDeRisco {

    private AlgoritmoRisco algoritmoAtual;
    private List<ObservadorRisco> observadores = new ArrayList<>();

    // Cliente troca o algoritmo sem conhecer implementação
    public void mudarAlgoritmo(AlgoritmoRisco novo) {
        System.out.println("Trocando algoritmo dinamicamente...");
        this.algoritmoAtual = novo;
    }

    // Registrar observers
    public void adicionarObservador(ObservadorRisco obs) {
        observadores.add(obs);
    }

    // Notifica todos os observers
    private void notificar(double resultado) {
        for (ObservadorRisco o : observadores) {
            o.atualizar(resultado);
        }
    }

    // Processa usando o algoritmo selecionado
    public double processar(ContextoRisco contexto) {
        if (algoritmoAtual == null) {
            throw new IllegalStateException("Nenhum algoritmo selecionado!");
        }

        double resultado = algoritmoAtual.calcular(contexto);

        // Notifica todos os observadores (Observer Pattern)
        notificar(resultado);

        return resultado;
    }
}