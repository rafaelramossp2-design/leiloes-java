
/**
 * Listagem de produtos cadastrados no banco de dados.
 */
public class listagemVIEW extends javax.swing.JFrame {

    public listagemVIEW() {
        initComponents();
        aplicarEstilo();
        carregarProdutosNaTabela();
    }

    private void aplicarEstilo() {
        UiTheme.estilizarJanela(this, "Leilões — Produtos cadastrados");
        UiTheme.estilizarTitulo(jLabelTitulo);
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
        for (ProdutosDTO p : dao.listarProdutos()) {
            model.addRow(new Object[]{
                p.getId(),
                p.getNome(),
                p.getValor(),
                p.getStatus()
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaProdutos = new javax.swing.JTable();
        jButtonAtualizar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabelTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitulo.setText("Itens cadastrados");

        tabelaProdutos.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "ID", "Nome", "Valor (R$)", "Status"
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
                        .addComponent(jLabelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 520, Short.MAX_VALUE)
                        .addComponent(jScrollPane1)
                        .addComponent(jButtonAtualizar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(jLabelTitulo)
                        .addGap(14, 14, 14)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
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
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaProdutos;
    // End of variables declaration//GEN-END:variables
}
