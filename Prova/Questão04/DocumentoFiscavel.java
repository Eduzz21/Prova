package Prova.Questao01.Questão04;



  //Representa o documento fiscal eletrônico (NF-e) a ser validado.
 //Atua como o "Request" que passa pela Chain of Responsibility.

public class DocumentoFiscavel {
    private String numeroNF;
    private boolean xmlValido = false;
    private boolean certificadoValido = false;
    private double valorImpostosCalculado = 0.0;
    int falhasContadas = 0; // Para o Circuit Breaker

    public DocumentoFiscavel(String numeroNF) {
        this.numeroNF = numeroNF;
    }

    public void registrarFalha() {
        this.falhasContadas++;
    }

    public boolean isExcedeuLimiteFalhas(int limite) {
        return this.falhasContadas >= limite;
    }

    // Getters e Setters (simplificados)
    public String getNumeroNF() { return numeroNF; }
    public boolean isXmlValido() { return xmlValido; }
    public void setXmlValido(boolean xmlValido) { this.xmlValido = xmlValido; }
    public boolean isCertificadoValido() { return certificadoValido; }
    public void setCertificadoValido(boolean certificadoValido) { this.certificadoValido = certificadoValido; }
    public void setValorImpostosCalculado(double valorImpostosCalculado) { this.valorImpostosCalculado = valorImpostosCalculado; }
}