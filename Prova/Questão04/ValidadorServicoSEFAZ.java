package Prova.Questao01.Questão04;

class ValidadorServicoSEFAZ extends AbstractValidador {
    @Override
    public ResultadoValidacao validar(DocumentoFiscavel documento) {
        System.out.println("  -> 5. Validacao de Serviço SEFAZ (Consulta Online) iniciada.");
        
        // Restrição: SÓ DEVE EXECUTAR SE ANTERIORES PASSARAM
        if (!documento.isXmlValido() || !documento.isCertificadoValido()) {
            System.out.println("  -> [SKIP] Validação SEFAZ pulada (Pré-requisito falhou).");
            return delegar(documento);
        }

        boolean sucesso = Math.random() > 0.1; // 90% de chance de sucesso
        if (sucesso) {
            return delegar(documento);
        } else {
            documento.registrarFalha();
            return new ResultadoValidacao(false, "Erro 5: SEFAZ fora do ar ou rejeitou o documento.");
        }
    }
}