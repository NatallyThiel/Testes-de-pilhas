public class ListaEncadeada<T> {
    private Node<T> inicio;
    private int tamanho;

    public ListaEncadeada() {
        inicio = null;
        tamanho = 0;
    }

    public void adicionarNoInicio(T valor) {
        Node<T> novo = new Node<>(valor);
        novo.proximo = inicio;
        inicio = novo;
        tamanho++;
    }

    public void adicionarNoFim(T valor) {
        Node<T> novo = new Node<>(valor);
        if (inicio == null) {
            inicio = novo;
        } else {
            Node<T> atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
        tamanho++;
    }

    public void adicionarNaPosicao(int posicao, T valor) {
        if (posicao < 0 || posicao > tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida");
        }
        if (posicao == 0) {
            adicionarNoInicio(valor);
            return;
        }
        Node<T> novo = new Node<>(valor);
        Node<T> atual = inicio;
        for (int i = 0; i < posicao - 1; i++) {
            atual = atual.proximo;
        }
        novo.proximo = atual.proximo;
        atual.proximo = novo;
        tamanho++;
    }


    public T removerDoInicio() {
        if (inicio == null) return null;
        T valor = inicio.valor;
        inicio = inicio.proximo;
        tamanho--;
        return valor;
    }

    public T removerDoFim() {
        if (inicio == null) return null;

        if (inicio.proximo == null) {
            T valor = inicio.valor;
            inicio = null;
            tamanho--;
            return valor;
        }

        Node<T> atual = inicio;
        while (atual.proximo.proximo != null) {
            atual = atual.proximo;
        }
        T valor = atual.proximo.valor;
        atual.proximo = null;
        tamanho--;
        return valor;
    }

    public T removerDaPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida");
        }

        if (posicao == 0) return removerDoInicio();

        Node<T> atual = inicio;
        for (int i = 0; i < posicao - 1; i++) {
            atual = atual.proximo;
        }
        T valor = atual.proximo.valor;
        atual.proximo = atual.proximo.proximo;
        tamanho--;
        return valor;
    }

    public T removerPorValor(T elemento) {
        if (inicio == null) return null;

        if (inicio.valor.equals(elemento)) {
            return removerDoInicio();
        }

        Node<T> atual = inicio;
        while (atual.proximo != null && !atual.proximo.valor.equals(elemento)) {
            atual = atual.proximo;
        }

        if (atual.proximo == null) return null;

        T valor = atual.proximo.valor;
        atual.proximo = atual.proximo.proximo;
        tamanho--;
        return valor;
    }

    public T buscar(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida");
        }

        Node<T> atual = inicio;
        for (int i = 0; i < posicao; i++) {
            atual = atual.proximo;
        }

        return atual.valor;
    }

    public int buscarPosicao(T valor) {
        Node<T> atual = inicio;
        int index = 0;

        while (atual != null) {
            if (atual.valor.equals(valor)) return index;
            atual = atual.proximo;
            index++;
        }

        return -1;
    }

    public void atualizar(int posicao, T novoValor) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida");
        }

        Node<T> atual = inicio;
        for (int i = 0; i < posicao; i++) {
            atual = atual.proximo;
        }

        atual.valor = novoValor;
    }

    public int tamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public void limpar() {
        inicio = null;
        tamanho = 0;
    }

    public void exibir() {
        Node<T> atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " -> ");
            atual = atual.proximo;
        }
        System.out.println("null");
    }
}
