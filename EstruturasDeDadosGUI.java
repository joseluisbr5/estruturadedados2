import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Aplicação completa de GUI para três estruturas:
 *  - Lista Encadeada Simples
 *  - Lista Duplamente Encadeada
 *  - Lista Encadeada Circular
 *
 * Observações:
 *  - Implementações manuais usando nós e referências (sem usar ArrayList/LinkedList para dados).
 *  - A GUI usa DefaultListModel apenas para exibição (não para armazenar os dados da lista).
 *  - Operações: Inserção (início, fim, posição), Busca (por valor), Remoção (por valor) e Listagem.
 */
public class EstruturasDeDadosGUI extends JFrame {

    public EstruturasDeDadosGUI() {
        super("Estruturas de Dados — Listas Encadeadas (GUI)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(720, 520);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Lista Simples", new PainelListaSimples());
        tabs.addTab("Lista Dupla", new PainelListaDupla());
        tabs.addTab("Lista Circular", new PainelListaCircular());

        add(tabs);
    }

    // ----------------------------- LISTA SIMPLES ----------------------------- //
    static class PainelListaSimples extends JPanel {
        static class Node {
            String valor;
            Node proximo;
            Node(String v) { this.valor = v; }
        }

        static class ListaSimples {
            Node inicio;

            void inserirInicio(String v) {
                Node n = new Node(v);
                n.proximo = inicio;
                inicio = n;
            }

            void inserirFim(String v) {
                Node n = new Node(v);
                if (inicio == null) {
                    inicio = n;
                    return;
                }
                Node a = inicio;
                while (a.proximo != null) a = a.proximo;
                a.proximo = n;
            }

            boolean inserirPosicao(int pos, String v) {
                if (pos < 0) return false;
                if (pos == 0) { inserirInicio(v); return true; }
                Node a = inicio;
                int i = 0;
                while (a != null && i < pos - 1) { a = a.proximo; i++; }
                if (a == null) return false;
                Node n = new Node(v);
                n.proximo = a.proximo;
                a.proximo = n;
                return true;
            }

            boolean removerPorValor(String v) {
                if (inicio == null) return false;
                if (inicio.valor.equals(v)) { inicio = inicio.proximo; return true; }
                Node a = inicio;
                while (a.proximo != null && !a.proximo.valor.equals(v)) a = a.proximo;
                if (a.proximo == null) return false;
                a.proximo = a.proximo.proximo;
                return true;
            }

            boolean buscar(String v) {
                Node a = inicio;
                while (a != null) {
                    if (a.valor.equals(v)) return true;
                    a = a.proximo;
                }
                return false;
            }

            void preencherModelo(DefaultListModel<String> model) {
                model.clear();
                Node a = inicio;
                int idx = 0;
                while (a != null) {
                    model.addElement("[" + idx + "] " + a.valor);
                    a = a.proximo;
                    idx++;
                }
            }
        }

        private final ListaSimples lista = new ListaSimples();
        private final JTextField txtValor = new JTextField(12);
        private final JTextField txtPos = new JTextField(5);
        private final DefaultListModel<String> model = new DefaultListModel<>();

        PainelListaSimples() {
            setLayout(new BorderLayout(10,10));
            setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

            JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
            topo.add(new JLabel("Valor:"));
            topo.add(txtValor);
            topo.add(new JLabel("Posição:"));
            topo.add(txtPos);

            JButton bIni = new JButton("Inserir Início");
            JButton bFim = new JButton("Inserir Fim");
            JButton bPos = new JButton("Inserir na Posição");
            JButton bRem = new JButton("Remover");
            JButton bBus = new JButton("Buscar");
            JButton bLis = new JButton("Listar");

            topo.add(bIni); topo.add(bFim); topo.add(bPos);
            topo.add(bRem); topo.add(bBus); topo.add(bLis);

            add(topo, BorderLayout.NORTH);

            JList<String> listaView = new JList<>(model);
            add(new JScrollPane(listaView), BorderLayout.CENTER);

            // Ações
            bIni.addActionListener(e -> { inserir(txtValor.getText(), "inicio"); });
            bFim.addActionListener(e -> { inserir(txtValor.getText(), "fim"); });
            bPos.addActionListener(e -> { inserir(txtValor.getText(), "pos"); });
            bRem.addActionListener(e -> remover());
            bBus.addActionListener(e -> buscar());
            bLis.addActionListener(e -> lista.preencherModelo(model));
        }

        private void inserir(String valor, String tipo) {
            if (valor.isEmpty()) { alerta("Digite um valor!"); return; }
            switch (tipo) {
                case "inicio" -> lista.inserirInicio(valor);
                case "fim" -> lista.inserirFim(valor);
                case "pos" -> {
                    try {
                        int pos = Integer.parseInt(txtPos.getText());
                        if (!lista.inserirPosicao(pos, valor)) alerta("Posição inválida!");
                    } catch (Exception e) { alerta("Digite uma posição válida!"); }
                }
            }
            lista.preencherModelo(model);
        }

        private void remover() {
            String valor = txtValor.getText();
            if (!lista.removerPorValor(valor)) alerta("Valor não encontrado.");
            lista.preencherModelo(model);
        }

        private void buscar() {
            String valor = txtValor.getText();
            boolean ok = lista.buscar(valor);
            JOptionPane.showMessageDialog(this, ok ? "Valor encontrado!" : "Valor não encontrado.");
        }

        private void alerta(String msg) { JOptionPane.showMessageDialog(this, msg); }
    }

    // ----------------------------- LISTA DUPLA ----------------------------- //
    static class PainelListaDupla extends JPanel {
        static class Node {
            String valor;
            Node prox, ant;
            Node(String v) { this.valor = v; }
        }

        static class ListaDupla {
            Node inicio, fim;

            void inserirInicio(String v) {
                Node n = new Node(v);
                if (inicio == null) inicio = fim = n;
                else { n.prox = inicio; inicio.ant = n; inicio = n; }
            }

            void inserirFim(String v) {
                Node n = new Node(v);
                if (fim == null) inicio = fim = n;
                else { fim.prox = n; n.ant = fim; fim = n; }
            }

            boolean removerPorValor(String v) {
                Node a = inicio;
                while (a != null && !a.valor.equals(v)) a = a.prox;
                if (a == null) return false;
                if (a == inicio) inicio = a.prox;
                if (a == fim) fim = a.ant;
                if (a.ant != null) a.ant.prox = a.prox;
                if (a.prox != null) a.prox.ant = a.ant;
                return true;
            }

            boolean buscar(String v) {
                Node a = inicio;
                while (a != null) {
                    if (a.valor.equals(v)) return true;
                    a = a.prox;
                }
                return false;
            }

            void preencherModelo(DefaultListModel<String> model, boolean reverso) {
                model.clear();
                if (!reverso) {
                    Node a = inicio; int idx = 0;
                    while (a != null) { model.addElement("[" + idx++ + "] " + a.valor); a = a.prox; }
                } else {
                    Node a = fim; int idx = 0;
                    while (a != null) { model.addElement("[" + idx++ + "] " + a.valor); a = a.ant; }
                }
            }
        }

        private final ListaDupla lista = new ListaDupla();
        private final JTextField txtValor = new JTextField(12);
        private final DefaultListModel<String> model = new DefaultListModel<>();

        PainelListaDupla() {
            setLayout(new BorderLayout(10,10));
            setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

            JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
            topo.add(new JLabel("Valor:"));
            topo.add(txtValor);

            JButton bIni = new JButton("Inserir Início");
            JButton bFim = new JButton("Inserir Fim");
            JButton bRem = new JButton("Remover");
            JButton bBus = new JButton("Buscar");
            JButton bLis = new JButton("Listar →");
            JButton bLisRev = new JButton("Listar ←");

            topo.add(bIni); topo.add(bFim);
            topo.add(bRem); topo.add(bBus);
            topo.add(bLis); topo.add(bLisRev);
            add(topo, BorderLayout.NORTH);

            JList<String> listaView = new JList<>(model);
            add(new JScrollPane(listaView), BorderLayout.CENTER);

            bIni.addActionListener(e -> { lista.inserirInicio(txtValor.getText()); lista.preencherModelo(model, false); });
            bFim.addActionListener(e -> { lista.inserirFim(txtValor.getText()); lista.preencherModelo(model, false); });
            bRem.addActionListener(e -> { lista.removerPorValor(txtValor.getText()); lista.preencherModelo(model, false); });
            bBus.addActionListener(e -> JOptionPane.showMessageDialog(this, lista.buscar(txtValor.getText()) ? "Valor encontrado" : "Valor não encontrado"));
            bLis.addActionListener(e -> lista.preencherModelo(model, false));
            bLisRev.addActionListener(e -> lista.preencherModelo(model, true));
        }
    }

    // ----------------------------- LISTA CIRCULAR ----------------------------- //
    static class PainelListaCircular extends JPanel {
        static class Node {
            String valor;
            Node prox;
            Node(String v) { this.valor = v; }
        }

        static class ListaCircular {
            Node inicio, fim;

            void inserirFim(String v) {
                Node n = new Node(v);
                if (inicio == null) { inicio = fim = n; fim.prox = inicio; }
                else { fim.prox = n; fim = n; fim.prox = inicio; }
            }

            boolean removerPorValor(String v) {
                if (inicio == null) return false;
                Node a = inicio, ant = fim;
                do {
                    if (a.valor.equals(v)) {
                        ant.prox = a.prox;
                        if (a == inicio) inicio = a.prox;
                        if (a == fim) fim = ant;
                        return true;
                    }
                    ant = a; a = a.prox;
                } while (a != inicio);
                return false;
            }

            boolean buscar(String v) {
                if (inicio == null) return false;
                Node a = inicio;
                do { if (a.valor.equals(v)) return true; a = a.prox; } while (a != inicio);
                return false;
            }

            void preencherModelo(DefaultListModel<String> model) {
                model.clear();
                if (inicio == null) return;
                Node a = inicio; int idx = 0;
                do { model.addElement("[" + idx++ + "] " + a.valor); a = a.prox; } while (a != inicio);
            }
        }

        private final ListaCircular lista = new ListaCircular();
        private final JTextField txtValor = new JTextField(12);
        private final DefaultListModel<String> model = new DefaultListModel<>();

        PainelListaCircular() {
            setLayout(new BorderLayout(10,10));
            setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

            JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
            topo.add(new JLabel("Valor:"));
            topo.add(txtValor);

            JButton bIns = new JButton("Inserir");
            JButton bRem = new JButton("Remover");
            JButton bBus = new JButton("Buscar");
            JButton bLis = new JButton("Listar");

            topo.add(bIns); topo.add(bRem); topo.add(bBus); topo.add(bLis);
            add(topo, BorderLayout.NORTH);

            JList<String> listaView = new JList<>(model);
            add(new JScrollPane(listaView), BorderLayout.CENTER);

            bIns.addActionListener(e -> { lista.inserirFim(txtValor.getText()); lista.preencherModelo(model); });
            bRem.addActionListener(e -> { lista.removerPorValor(txtValor.getText()); lista.preencherModelo(model); });
            bBus.addActionListener(e -> JOptionPane.showMessageDialog(this, lista.buscar(txtValor.getText()) ? "Valor encontrado" : "Valor não encontrado"));
            bLis.addActionListener(e -> lista.preencherModelo(model));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EstruturasDeDadosGUI().setVisible(true));
    }
}
