package Prova.Questao01;


// CONTEXTO (objeto com os parâmetros necessários)

public class ContextoRisco {

    double valorPortfolio;
    double volatilidade;
    double taxaJuros;

    public ContextoRisco(double valorPortfolio, double volatilidade, double taxaJuros) {
        this.valorPortfolio = valorPortfolio;
        this.volatilidade = volatilidade;
        this.taxaJuros = taxaJuros;
    }
}
