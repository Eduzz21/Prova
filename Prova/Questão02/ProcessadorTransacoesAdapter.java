package Prova.Questao01.Questão02;

import java.util.HashMap;

// Adapter que traduz a interface moderna para a interface legada.
// Também traduz respostas do legado para o novo formato.
// Resolve diretamente o problema proposto no enunciado.
public class ProcessadorTransacoesAdapter implements ProcessadorTransacoes {

    private SistemaBancarioLegado legado;

    public ProcessadorTransacoesAdapter(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    @Override
    public RespostaProcessamento autorizar(String cartao, double valor, String moeda) {

        HashMap<String, Object> parametros = new HashMap<>();

        // Campos existentes na interface moderna
        parametros.put("cartao", cartao);
        parametros.put("valor", valor);

        // Conversão através da Factory Method
        int codigoMoeda = MoedaFactory.obterCodigoMoeda(moeda);
        parametros.put("moeda_codigo", codigoMoeda);

        // Exemplo de campo obrigatório do legado que não existe no sistema moderno
        parametros.put("canal_transacao", "APP_MOBILE");

        HashMap<String, Object> respostaLegado = legado.processarTransacao(parametros);

        // Conversão de resposta (legado → moderno)
        boolean sucesso = "OK".equals(respostaLegado.get("status"));
        String mensagem = (String) respostaLegado.get("mensagem");

        return new RespostaProcessamento(sucesso, mensagem);
    }
}
