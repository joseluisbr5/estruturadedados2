package ListaSimples;

public class

Main {
    public static void main(String[] args) {
        ListaSimples lista = new ListaSimples();

        lista.inserir(10);
        lista.inserir(20);
        lista.inserir(30);
        lista.listar();

        System.out.println("Busca 20: " + lista.buscar(20));
        lista.remover(20);
        lista.listar();
    }
}
