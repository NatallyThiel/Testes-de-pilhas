public class Pilha<T> {
    private Node<T> topo;

    public Pilha() {
        topo = null;
    }

    public void empilhar(T valor) {
        Node<T> novo = new Node<>(valor);
        novo.proximo = topo;
        topo = novo;
    }

    public T desempilhar() {
        if (topo == null) return null;

        T valor = topo.valor;
        topo = topo.proximo;
        return valor;
    }

    public T topo() {
        if (topo == null) return null;
        return topo.valor;
    }

    public boolean estaVazia() {
        return topo == null;
    }

    public void exibir() {
        Node<T> atual = topo;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}
