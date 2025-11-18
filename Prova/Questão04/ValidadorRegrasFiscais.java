package Prova.Questao01.Questão04;


class ValidadorRegrasFiscais extends AbstractValidador {
    @Override
    public ResultadoValidacao validar(DocumentoFiscavel documento) {
        System.out.println("  -> 3. Validação de Regras Fiscais (Impostos) iniciada.");
        // Restrição: SÓ DEVE EXECUTAR SE ANTERIORES PASSARAM
        if (!documento.isXmlValido() || !documento.isCertificadoValido()) {
            System.out.println("  -> [SKIP] Validação Fiscal pulada (Pré-requisito falhou).");
            return delegar(documento); // Ou retornar falha, dependendo da regra
        }
        
        boolean sucesso = Math.random() > 0.2; // 80% de chance de sucesso
        if (sucesso) {
            documento.setValorImpostosCalculado(100.00);
            return delegar(documento);
        } else {
            documento.registrarFalha();
            return new ResultadoValidacao(false, "Erro 3: Cálculo de impostos inconsistente.");
        }
    }
}