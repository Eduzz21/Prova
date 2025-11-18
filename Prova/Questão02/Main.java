package Prova.Questao01.Questão02;

public class Main {
    public static void main(String[] args) {

        SistemaBancarioLegado sistemaLegado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new ProcessadorTransacoesAdapter(sistemaLegado);

        // Testes originais:
        RespostaProcessamento r1 = processador.autorizar("1111-2222-3333-4444", 150.75, "BRL");
        System.out.println("Resultado BRL: " + r1.getMensagem());

        RespostaProcessamento r2 = processador.autorizar("8888-9999-0000-7777", 50, "USD");
        System.out.println("Resultado USD: " + r2.getMensagem());

        // Teste ADICIONAL para a moeda EUR:
        RespostaProcessamento r4 = processador.autorizar("5555-6666-7777-8888", 99.99, "EUR");
        System.out.println("Resultado EUR: " + r4.getMensagem()); // Deve retornar "Transação autorizada..."

        // Teste de moeda inválida:
        RespostaProcessamento r3 = processador.autorizar("4444-3333-2222-1111", 20, "JPY");
        System.out.println("Resultado JPY (Inválida): " + r3.getMensagem()); // Deve falhar no legado por moeda_codigo = -1
    }
}