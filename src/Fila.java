public class Fila<T> {
    private Node<T> inicio;
    private Node<T> fim;

    public Fila() {
        inicio = null;
        fim = null;
    }

    public void enfileirar(T valor) {
        Node<T> novo = new Node<>(valor);
        if (fim != null) {
            fim.proximo = novo;
        } else {
            inicio = novo;
        }
        fim = novo;
    }

    public T desenfileirar() {
        if (inicio == null) return null;

        T valor = inicio.valor;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }

        return valor;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public void exibir() {
        Node<T> atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}
