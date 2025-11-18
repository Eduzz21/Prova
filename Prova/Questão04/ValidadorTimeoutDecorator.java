package Prova.Questao01.Questão04;

/**
 * Decorator para adicionar um limite de tempo (timeout) a qualquer Validador.
 */
public class ValidadorTimeoutDecorator extends AbstractValidador {
    private final ValidadorNF_e validadorDecorado;
    private final long timeoutMillis;

    public ValidadorTimeoutDecorator(ValidadorNF_e validadorDecorado, long timeoutMillis) {
        this.validadorDecorado = validadorDecorado;
        this.timeoutMillis = timeoutMillis;
    }

    @Override
    public ResultadoValidacao validar(DocumentoFiscavel documento) {
        System.out.println("  [DECORATOR: Timeout] Iniciando com limite de " + timeoutMillis + "ms.");
        
        // Simulação de execução em thread para controle de tempo (simplificado)
        try {
            Thread.sleep((long) (Math.random() * (timeoutMillis * 1.5))); // Simula tempo variável
            
            // Se o tempo não excedeu (simulação), chama o validador interno
            if (Math.random() > 0.3) { // 70% de chance de passar no timeout
                 return validadorDecorado.validar(documento);
            } else {
                documento.registrarFalha();
                return new ResultadoValidacao(false, "Erro Decorator: Timeout de " + timeoutMillis + "ms excedido.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            documento.registrarFalha();
            return new ResultadoValidacao(false, "Erro Decorator: Validacao interrompida.");
        }
    }
}