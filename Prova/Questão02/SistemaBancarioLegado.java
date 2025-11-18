package Prova.Questao01.Questão02;

import java.util.HashMap;

// Sistema legado que possui assinatura incompatível com a interface atual.
// Depende de HashMap e códigos obsoletos.
// É exatamente esse cenário que o padrão Adapter se propõe a resolver.
public class SistemaBancarioLegado {

    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {

        HashMap<String, Object> resposta = new HashMap<>();

        // Simulação simples de "processamento"
        if (parametros.containsKey("cartao") &&
            parametros.containsKey("valor") &&
            parametros.containsKey("moeda_codigo")) {

            resposta.put("status", "OK");
            resposta.put("mensagem", "Transacao autorizada no sistema legado.");
        } else {
            resposta.put("status", "ERRO");
            resposta.put("mensagem", "Parametros obrigatorios ausentes no legado.");
        }

        return resposta;
        
    }
}
