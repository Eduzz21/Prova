package Prova.Questao01;

// INTERFACE BASE (HERANÇA DE INTERFACE)
// Todo algoritmo de risco DEVE implementar esse método.
// Isso garante polimorfismo: todos podem ser usados da mesma forma.

public interface AlgoritmoRisco {
    double calcular(ContextoRisco contexto);
}