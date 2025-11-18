package Prova.Questao01.Questão04;

/**
 * Interface Strategy para gerenciar o commit ou rollback da transação.
 */
public interface EstrategiaTransacao {
    void executarCommit();
    void executarRollback();
}