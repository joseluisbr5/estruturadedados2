package ListaSimples;

public class ListaSimples {
    Node inicio;

    public void inserir(int valor) {
        Node novo = new Node(valor);
        if (inicio == null) {
            inicio = novo;
        } else {
            Node atual = inicio;
            while (atual.proximo != null)
                atual = atual.proximo;
            atual.proximo = novo;
        }
    }

    public void listar() {
        Node atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }

    public boolean buscar(int valor) {
        Node atual = inicio;
        while (atual != null) {
            if (atual.valor == valor)
                return true;
            atual = atual.proximo;
        }
        return false;
    }

    public void remover(int valor) {
        if (inicio == null) return;
        if (inicio.valor == valor) {
            inicio = inicio.proximo;
            return;
        }
        Node atual = inicio;
        while (atual.proximo != null && atual.proximo.valor != valor)
            atual = atual.proximo;

        if (atual.proximo != null)
            atual.proximo = atual.proximo.proximo;
    }
}
