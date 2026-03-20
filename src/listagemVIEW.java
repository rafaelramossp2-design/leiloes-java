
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
        UiTheme.estilizarBotaoPrimario(jButtonVender);
        UiTheme.estilizarBotaoSecundario(jButtonConsultarVendas);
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

    private void venderProdutoSelecionado() {
        int linha = tabelaProdutos.getSelectedRow();
        if (linha < 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione um produto na tabela para vender.",
                    "Vender produto",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        Object idObj = tabelaProdutos.getValueAt(linha, 0);
        String status = String.valueOf(tabelaProdutos.getValueAt(linha, 3));
        if (ProdutosDAO.STATUS_VENDIDO.equals(status)) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Este produto já está marcado como vendido.",
                    "Vender produto",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int id = (idObj instanceof Number) ? ((Number) idObj).intValue() : Integer.parseInt(idObj.toString());

        ProdutosDAO dao = new ProdutosDAO();
        boolean ok = dao.venderProduto(id);
        if (ok) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Produto vendido com sucesso!",
                    "Vender produto",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            carregarProdutosNaTabela();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Não foi possível concluir a venda. Verifique se o produto está \"A Venda\" e a conexão com o banco.",
                    "Vender produto",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirConsultaVendas() {
        vendasVIEW tela = new vendasVIEW();
        tela.setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelTitulo = new javax.swing.JLabel();
        jLabelContador = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaProdutos = new javax.swing.JTable();
        jButtonVender = new javax.swing.JButton();
        jButtonConsultarVendas = new javax.swing.JButton();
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

        jButtonVender.setText("Vender produto");
        jButtonVender.addActionListener(evt -> venderProdutoSelecionado());

        jButtonConsultarVendas.setText("Consultar Vendas");
        jButtonConsultarVendas.addActionListener(evt -> abrirConsultaVendas());

        jButtonAtualizar.setText("Atualizar listagem");
        jButtonAtualizar.addActionListener(this::jButtonAtualizarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE)
                        .addComponent(jLabelContador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(jButtonVender, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButtonConsultarVendas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addComponent(jButtonAtualizar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(jLabelTitulo)
                        .addGap(8, 8, 8)
                        .addComponent(jLabelContador)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonVender)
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
    private javax.swing.JButton jButtonConsultarVendas;
    private javax.swing.JButton jButtonVender;
    private javax.swing.JLabel jLabelContador;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaProdutos;
    // End of variables declaration//GEN-END:variables
}
