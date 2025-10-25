package ListaDupla;

public class ListaDupla {
    Node inicio, fim;

    // Inserção no fim
    public void inserir(int valor) {
        Node novo = new Node(valor);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
    }

    // Listagem
    public void listar() {
        Node atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
    // Listagem reversa (do fim pro início)
    public void listarReverso() {
        Node atual = fim;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.anterior;
        }
        System.out.println();
    }

    // Busca
    public boolean buscar(int valor) {
        Node atual = inicio;
        while (atual != null) {
            if (atual.valor == valor) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    // Remoção
    public void remover(int valor) {
        Node atual = inicio;
        while (atual != null && atual.valor != valor) {
            atual = atual.proximo;
        }

        if (atual == null) return; // não encontrado

        if (atual == inicio) {
            inicio = atual.proximo;
            if (inicio != null) inicio.anterior = null;
        } else if (atual == fim) {
            fim = atual.anterior;
            if (fim != null) fim.proximo = null;
        } else {
            atual.anterior.proximo = atual.proximo;
            atual.proximo.anterior = atual.anterior;
        }
    }
}
