package Prova.Questao01.Questão04;

/**
 * Interface Handler (Cadeia de Responsabilidade).
 * Define a interface de processamento e a capacidade de definir o próximo na cadeia.
 */
public interface ValidadorNF_e {
    void setProximo(ValidadorNF_e proximo);
    ResultadoValidacao validar(DocumentoFiscavel documento);
}