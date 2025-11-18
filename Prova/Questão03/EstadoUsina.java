package Prova.Questao01.Questão03;

// Interface base para todos os estados da usina nuclear.
// O padrão State permite que cada estado controle suas próprias regras
// de transição e valide suas próprias condições.
public interface EstadoUsina {
    void verificarTransicoes(UsinaContexto contexto);
    String getNome();
}
