package Prova.Questao01.Questão04;

/**
 * Concrete Handler: Validador de Banco de Dados (Duplicidade).
 * É o validador que precisa de rollback, usando o padrão Strategy.
 */
public class ValidadorBancoDeDados extends AbstractValidador {
    
    // Injeta a Estratégia de Transação
    private EstrategiaTransacao estrategiaTransacao;

    public ValidadorBancoDeDados(EstrategiaTransacao estrategiaTransacao) {
        this.estrategiaTransacao = estrategiaTransacao;
    }

    @Override
    public ResultadoValidacao validar(DocumentoFiscavel documento) {
        System.out.println("  -> 4. Validacao de Duplicidade (DB) iniciada.");

        // 1. Simulação de inserção no DB e abertura de transação
        boolean duplicidadeEncontrada = Math.random() < 0.1; // 10% de chance de duplicidade

        if (duplicidadeEncontrada) {
            documento.registrarFalha();
            return new ResultadoValidacao(false, "Erro 4: Duplicidade de numero de NF-e encontrada no DB.");
        }

        // 2. Se a validação passou, executa a ação de transação (inserção)
        System.out.println("  -> Transacao DB aberta: insercao de metadados temporaria.");
        
        // 3. Delega para o próximo validador (Validador 5)
        ResultadoValidacao resultadoSubsequente = delegar(documento);

        // 4. Se a validação subsequente falhar, executa o ROLLBACK (Strategy)
        if (!resultadoSubsequente.isSucesso()) {
            this.estrategiaTransacao.executarRollback();
        } else {
            // Se tudo passou, executa o COMMIT
            this.estrategiaTransacao.executarCommit();
        }
        
        return resultadoSubsequente;
    }
}