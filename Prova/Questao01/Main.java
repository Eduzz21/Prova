package Prova.Questao01;




// MAIN — Exemplo de uso

public class Main {

    public static void main(String[] args) {

        // Criando o contexto com os dados
        ContextoRisco contexto = new ContextoRisco(
                100000,   // valor do portfólio
                0.25,     // volatilidade
                0.12      // taxa de juros
        );

        FabricaAlgoritmos fabrica = new FabricaAlgoritmos();
        ProcessadorDeRisco processador = new ProcessadorDeRisco();

        // Adicionando um observador
        processador.adicionarObservador(new ObservadorConsole());

        // Usando Factory para criar algoritmos
        AlgoritmoRisco var = fabrica.criar("var");
        AlgoritmoRisco es = fabrica.criar("es");
        AlgoritmoRisco stress = fabrica.criar("stress");

        //Executando

        processador.mudarAlgoritmo(var);
        processador.processar(contexto);

        processador.mudarAlgoritmo(es);
        processador.processar(contexto);

        processador.mudarAlgoritmo(stress);
        processador.processar(contexto);
    }
}
