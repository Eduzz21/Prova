package Prova.Questao01.Questão02;


// Factory Method responsável por traduzir moedas modernas para códigos do sistema legado.
// Foi escolhido para centralizar a lógica e manter o código aberto para extensão (SOLID).
public class MoedaFactory {

    public static int obterCodigoMoeda(String moeda) {
        switch (moeda.toUpperCase()) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
            default:
                // Código para moeda desconhecida
                return -1;
        }
    }
}
