package ListaCircular;

public class Main {
    public static void main(String[] args) {
        ListaCircular lista = new ListaCircular();

        lista.inserir(5);
        lista.inserir(10);
        lista.inserir(15);
        lista.listar();

        System.out.println("Buscar 10: " + lista.buscar(10)); // true
        System.out.println("Buscar 99: " + lista.buscar(99)); // false

        lista.remover(10);
        lista.listar();
    }
}
