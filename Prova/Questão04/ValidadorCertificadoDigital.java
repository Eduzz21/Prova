package Prova.Questao01.Questão04;

class ValidadorCertificadoDigital extends AbstractValidador {
    @Override
    public ResultadoValidacao validar(DocumentoFiscavel documento) {
        System.out.println("  -> 2. VaLIDACAO de Certificado Digital iniciada.");
        boolean sucesso = Math.random() > 0.1; // 90% de chance de sucesso
        if (sucesso) {
            documento.setCertificadoValido(true);
            return delegar(documento);
        } else {
            documento.registrarFalha();
            return new ResultadoValidacao(false, "Erro 2: Certificado expirado ou revogado.");
        }
    }
}