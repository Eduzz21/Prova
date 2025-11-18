
package Prova.Questao01;

// Um observador simples que só printa o resultado
public class ObservadorConsole implements ObservadorRisco {
    @Override
    public void atualizar(double resultado) {
        System.out.println("OBSERVADOR: Resultado do risco = " + resultado);
    }
}
