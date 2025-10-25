package ListaDupla;

public class
Main {
    public static void main(String[] args) {
        ListaDupla lista = new ListaDupla();

        lista.inserir(10);
        lista.inserir(20);
        lista.inserir(30);

        System.out.println("Listagem normal:");
        lista.listar();

        System.out.println("Listagem reversa:");
        lista.listarReverso();

        System.out.println("Buscar 20: " + lista.buscar(20));
        System.out.println("Buscar 50: " + lista.buscar(50));

        lista.remover(20);

        System.out.println("Após remover 20:");
        lista.listar();
    }
}
