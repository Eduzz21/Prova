package Prova.Questao01.Questão04;

/**
 * Base Abstrata para os Validadores (Concrete Handlers).
 */
public abstract class AbstractValidador implements ValidadorNF_e {
    protected ValidadorNF_e proximo;

    @Override
    public void setProximo(ValidadorNF_e proximo) {
        this.proximo = proximo;
    }

    // Método Template (HOOK) para delegar ao próximo, se houver sucesso
    protected ResultadoValidacao delegar(DocumentoFiscavel documento) {
        if (proximo != null) {
            return proximo.validar(documento);
        }
        // Fim da cadeia: sucesso total
        return new ResultadoValidacao(true, "Documento validado com sucesso em todas as etapas.");
    }
}