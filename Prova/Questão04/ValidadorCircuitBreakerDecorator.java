package Prova.Questao01.Questão04;

/**
 * Decorator para implementar o mecanismo de "Circuit Breaker" (interrupção após N falhas).
 * Este deve ser o primeiro na cadeia.
 */
public class ValidadorCircuitBreakerDecorator extends AbstractValidador {
    private final ValidadorNF_e validadorDecorado;
    private static final int LIMITE_FALHAS = 3;

    public ValidadorCircuitBreakerDecorator(ValidadorNF_e validadorDecorado) {
        this.validadorDecorado = validadorDecorado;
    }

    @Override
    public ResultadoValidacao validar(DocumentoFiscavel documento) {
        System.out.println("\n--- [Circuit Breaker] Verificando falhas acumuladas. ---");
        
        if (documento.isExcedeuLimiteFalhas(LIMITE_FALHAS)) {
            return new ResultadoValidacao(false, "Interrupicao! Limite de " + LIMITE_FALHAS + " falhas excedido pelo Circuit Breaker.");
        }

        // Chama o validador decorado (o próximo na cadeia)
        ResultadoValidacao resultado = validadorDecorado.validar(documento);

        // Se o resultado é falha, o Circuit Breaker registra
        if (!resultado.isSucesso()) {
            documento.registrarFalha();
        }

        // Passa a decisão para o próximo na cadeia (se o validador decorado não falhou)
        return resultado;
    }
}