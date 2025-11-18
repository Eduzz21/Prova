package Prova.Questao01.Questão04;

/**
 * Concrete Strategy: Implementação real do gerenciamento de transação de DB.
 */
public class TransacaoDBManager implements EstrategiaTransacao {
    
    @Override
    public void executarCommit() {
        System.out.println("  -> Transacao DB: COMMIT realizado com sucesso.");
    }

    @Override
    public void executarRollback() {
        System.out.println("  -> Transacao DB: ROLLBACK efetuado devido a falha subsequente!");
        // Lógica real para desfazer a inserção
    }
}