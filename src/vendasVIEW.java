
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * Tela de vendas: exibe apenas produtos com status &quot;Vendido&quot;.
 */
public class vendasVIEW extends javax.swing.JFrame {

    private static final NumberFormat FORMATO_MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public vendasVIEW() {
        initComponents();
        aplicarEstilo();
        carregarVendas();
    }

    private void aplicarEstilo() {
        UiTheme.estilizarJanela(this, "Leilões — Vendas");
        UiTheme.estilizarTitulo(jLabelTitulo);
        UiTheme.estilizarRotulo(jLabelContador);
        UiTheme.estilizarBotaoSecundario(jButtonAtualizar);
        UiTheme.estilizarTabela(tabelaVendas, jScrollPane1);
        if (getContentPane() instanceof javax.swing.JPanel) {
            ((javax.swing.JPanel) getContentPane()).setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24));
        }
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void carregarVendas() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tabelaVendas.getModel();
        model.setRowCount(0);

        ProdutosDAO dao = new ProdutosDAO();
        List<ProdutosDTO> vendidos = dao.listarProdutosVendidos();

        if (dao.getUltimoErroListagem() != null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    dao.getUltimoErroListagem(),
                    "Vendas",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            jLabelContador.setText("Total: — (erro ao carregar)");
            return;
        }

        for (ProdutosDTO p : vendidos) {
            model.addRow(new Object[]{
                p.getId(),
                p.getNome(),
                FORMATO_MOEDA.format(p.getValor()),
                p.getStatus()
            });
        }

        int n = vendidos.size();
        jLabelContador.setText(n == 1 ? "Total: 1 venda" : "Total: " + n + " vendas");
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabelTitulo = new javax.swing.JLabel();
        jLabelContador = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaVendas = new javax.swing.JTable();
        jButtonAtualizar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabelTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitulo.setText("Produtos vendidos");

        jLabelContador.setText("Total: —");

        tabelaVendas.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "ID", "Nome", "Valor", "Status"
                }
        ) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        });
        jScrollPane1.setViewportView(tabelaVendas);

        jButtonAtualizar.setText("Atualizar vendas");
        jButtonAtualizar.addActionListener(evt -> carregarVendas());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE)
                        .addComponent(jLabelContador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1)
                        .addComponent(jButtonAtualizar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(jLabelTitulo)
                        .addGap(8, 8, 8)
                        .addComponent(jLabelContador)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonAtualizar)
                        .addContainerGap(16, Short.MAX_VALUE));

        pack();
    }

    public static void main(String args[]) {
        UiTheme.aplicarNimbusSeDisponivel();
        java.awt.EventQueue.invokeLater(() -> new vendasVIEW().setVisible(true));
    }

    private javax.swing.JButton jButtonAtualizar;
    private javax.swing.JLabel jLabelContador;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaVendas;
}
