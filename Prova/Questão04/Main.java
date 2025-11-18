package Prova.Questao01.Questão04;

public class Main {
    public static void main(String[] args) {
        
        // 1. Instanciação das Estratégias (Strategy)
        EstrategiaTransacao dbManager = new TransacaoDBManager();

        // 2. Instanciação dos Validadores Concretos
        ValidadorNF_e validador5_Sefaz = new ValidadorServicoSEFAZ();
        ValidadorNF_e validador4_DB = new ValidadorBancoDeDados(dbManager);
        ValidadorNF_e validador3_Fiscais = new ValidadorRegrasFiscais();
        ValidadorNF_e validador2_Certificado = new ValidadorCertificadoDigital();
        ValidadorNF_e validador1_Schema = new ValidadorSchemaXML();

        // 3. Aplicação dos Decorators
        
        // Adiciona Timeout (ex: 100ms) ao Validador 5 e o conecta
        ValidadorNF_e v5_Timeout = new ValidadorTimeoutDecorator(validador5_Sefaz, 100);
        
        // Adiciona Timeout (ex: 50ms) ao Validador 4 e o conecta
        ValidadorNF_e v4_Timeout = new ValidadorTimeoutDecorator(validador4_DB, 50);

        // 4. Montagem da Cadeia de Responsabilidade (Chain of Responsibility)
        
        // Conecta os Validadores com seus Decorators de Timeout
        v4_Timeout.setProximo(v5_Timeout);
        validador3_Fiscais.setProximo(v4_Timeout); // 3 -> 4(Timeout)
        validador2_Certificado.setProximo(validador3_Fiscais); // 2 -> 3
        validador1_Schema.setProximo(validador2_Certificado); // 1 -> 2
        
        // 5. Aplicação do Decorator Circuit Breaker (no topo da cadeia)
        ValidadorNF_e inicioCadeia = new ValidadorCircuitBreakerDecorator(validador1_Schema);

        // --- Execução da Validação ---
        
        DocumentoFiscavel documento1 = new DocumentoFiscavel("123456789");
        System.out.println("\n");
        System.out.println("INICIANDO VALIDAÇÃO DO DOCUMENTO: " + documento1.getNumeroNF());
        System.out.println("");

        ResultadoValidacao resultado = inicioCadeia.validar(documento1);

        System.out.println("\n");
        System.out.println("RESULTADO FINAL: " + (resultado.isSucesso() ? "SUCESSO" : "FALHA"));
        System.out.println("MENSAGEM: " + resultado.getMensagem());
        System.out.println("Falhas registradas: " + documento1.falhasContadas);
        System.out.println("");
    }
}