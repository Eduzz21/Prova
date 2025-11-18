package Prova.Questao01;


// FACTORY METHOD — cria algoritmos sem o cliente saber detalhes

public class FabricaAlgoritmos {

    // Fabrica um algoritmo baseado em uma string (poderia ser enum)
    public AlgoritmoRisco criar(String tipo) {

        switch (tipo.toLowerCase()) {
            case "var":
                return new AlgoritmoVaR();

            case "es":
            case "expectedshortfall":
                return new AlgoritmoExpectedShortfall();

            case "stress":
            case "stresstest":
                return new AlgoritmoStressTest();

            default:
                throw new IllegalArgumentException("Tipo de algoritmo invalido!");
        }
    }
}