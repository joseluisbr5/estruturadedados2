package ListaCircular;

public class ListaCircular {
    Node inicio, fim;

    // Inserção no fim
    public void inserir(int valor) {
        Node novo = new Node(valor);
        if (inicio == null) {
            inicio = fim = novo;
            fim.proximo = inicio;
        } else {
            fim.proximo = novo;
            fim = novo;
            fim.proximo = inicio;
        }
    }

    // Listagem
    public void listar() {
        if (inicio == null) return;
        Node atual = inicio;
        do {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        } while (atual != inicio);
        System.out.println();
    }

    // Busca
    public boolean buscar(int valor) {
        if (inicio == null) return false;
        Node atual = inicio;
        do {
            if (atual.valor == valor) return true;
            atual = atual.proximo;
        } while (atual != inicio);
        return false;
    }

    // Remoção
    public void remover(int valor) {
        if (inicio == null) return;

        Node atual = inicio;
        Node anterior = fim;

        do {
            if (atual.valor == valor) {
                anterior.proximo = atual.proximo;
                if (atual == inicio) inicio = atual.proximo;
                if (atual == fim) fim = anterior;
                return;
            }
            anterior = atual;
            atual = atual.proximo;
        } while (atual != inicio);
    }
}
