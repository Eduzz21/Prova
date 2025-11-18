package Prova.Questao01.Questão04;

class ValidadorSchemaXML extends AbstractValidador {
    @Override
    public ResultadoValidacao validar(DocumentoFiscavel documento) {
        System.out.println("  -> 1. Validacao de Schema XML iniciada.");
        boolean sucesso = Math.random() > 0.1; // 90% de chance de sucesso
        if (sucesso) {
            documento.setXmlValido(true);
            return delegar(documento);
        } else {
            documento.registrarFalha();
            return new ResultadoValidacao(false, "Erro 1: Falha na conformidade do Schema XML.");
        }
    }
}