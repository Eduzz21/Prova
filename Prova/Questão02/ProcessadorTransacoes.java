package Prova.Questao01.Questão02;

// Interface moderna utilizada pelo sistema atual.
// Foi mantida simples para esconder a complexidade do legado.
// Justifica o uso do Adapter para compatibilizar interfaces incompatíveis.
public interface ProcessadorTransacoes {
    RespostaProcessamento autorizar(String cartao, double valor, String moeda);
}

