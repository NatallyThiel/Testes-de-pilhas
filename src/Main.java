//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Teste da lista encadeada
        ListaEncadeada<Integer> lista = new ListaEncadeada<>();
        lista.adicionarNoFim(10);
        lista.adicionarNoFim(20);
        lista.adicionarNoInicio(5);
        lista.adicionarNaPosicao(1, 15);
        lista.exibir(); // 5 -> 15 -> 10 -> 20 -> null

        lista.removerPorValor(15);
        lista.exibir(); // 5 -> 10 -> 20 -> null

        lista.atualizar(1, 99);
        lista.exibir(); // 5 -> 99 -> 20 -> null

        System.out.println("Valor na posição 2: " + lista.buscar(2));

        // Teste da pilha
        Pilha<String> pilha = new Pilha<>();
        pilha.empilhar("A");
        pilha.empilhar("B");
        pilha.empilhar("C");
        pilha.exibir(); // C B A
        pilha.desempilhar();
        pilha.exibir(); // B A

        // Teste da fila
        Fila<String> fila = new Fila<>();
        fila.enfileirar("X");
        fila.enfileirar("Y");
        fila.enfileirar("Z");
        fila.exibir(); // X Y Z
        fila.desenfileirar();
        fila.exibir(); // Y Z
    }
}