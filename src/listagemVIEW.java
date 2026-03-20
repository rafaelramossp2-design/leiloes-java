
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * Listagem de produtos cadastrados no banco de dados.
 */
public class listagemVIEW extends javax.swing.JFrame {

    private static final NumberFormat FORMATO_MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public listagemVIEW() {
        initComponents();
        aplicarEstilo();
        carregarProdutosNaTabela();
    }

    private void aplicarEstilo() {
        UiTheme.estilizarJanela(this, "Leilões — Produtos cadastrados");
        UiTheme.estilizarTitulo(jLabelTitulo);
        UiTheme.estilizarRotulo(jLabelContador);
        UiTheme.estilizarBotaoSecundario(jButtonAtualizar);
        UiTheme.estilizarTabela(tabelaProdutos, jScrollPane1);
        if (getContentPane() instanceof javax.swing.JPanel) {
            ((javax.swing.JPanel) getContentPane()).setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24));
        }
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void carregarProdutosNaTabela() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tabelaProdutos.getModel();
        model.setRowCount(0);

        ProdutosDAO dao = new ProdutosDAO();
        List<ProdutosDTO> produtos = dao.listarProdutos();

        if (dao.getUltimoErroListagem() != null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    dao.getUltimoErroListagem(),
                    "Listagem de produtos",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            jLabelContador.setText("Total: — (erro ao carregar)");
            return;
        }

        for (ProdutosDTO p : produtos) {
            String valorExibicao = FORMATO_MOEDA.format(p.getValor());
            model.addRow(new Object[]{
                p.getId(),
                p.getNome(),
                valorExibicao,
                p.getStatus()
            });
        }

        int n = produtos.size();
        jLabelContador.setText(n == 1 ? "Total: 1 produto" : "Total: " + n + " produtos");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelTitulo = new javax.swing.JLabel();
        jLabelContador = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaProdutos = new javax.swing.JTable();
        jButtonAtualizar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabelTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitulo.setText("Itens cadastrados");

        jLabelContador.setText("Total: —");

        tabelaProdutos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tabelaProdutos);

        jButtonAtualizar.setText("Atualizar listagem");
        jButtonAtualizar.addActionListener(this::jButtonAtualizarActionPerformed);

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
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonAtualizarActionPerformed(java.awt.event.ActionEvent evt) {
        carregarProdutosNaTabela();
    }

    public static void main(String args[]) {
        UiTheme.aplicarNimbusSeDisponivel();
        java.awt.EventQueue.invokeLater(() -> new listagemVIEW().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonAtualizar;
    private javax.swing.JLabel jLabelContador;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaProdutos;
    // End of variables declaration//GEN-END:variables
}
