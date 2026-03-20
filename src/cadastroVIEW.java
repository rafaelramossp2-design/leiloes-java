
/**
 * Tela principal do projeto — cadastro de produtos para leilão.
 */
public class cadastroVIEW extends javax.swing.JFrame {

    public cadastroVIEW() {
        initComponents();
        aplicarEstilo();
    }

    private void aplicarEstilo() {
        UiTheme.estilizarJanela(this, "Leilões — Cadastro de produtos");
        UiTheme.estilizarTitulo(jLabelTitulo);
        UiTheme.estilizarRotulo(jLabel1);
        UiTheme.estilizarRotulo(jLabel2);
        UiTheme.estilizarCampo(jTextField1);
        UiTheme.estilizarCampo(jTextField2);
        UiTheme.estilizarBotaoPrimario(jButton1);
        UiTheme.estilizarBotaoSecundario(jButton2);
        UiTheme.estilizarBotaoSecundario(jButtonConsultarVendas);
        if (getContentPane() instanceof javax.swing.JPanel) {
            ((javax.swing.JPanel) getContentPane()).setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 28, 24, 28));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelTitulo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButtonConsultarVendas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabelTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitulo.setText("Casa de Leilões — Cadastro");

        jLabel1.setText("Nome do produto");

        jTextField1.setToolTipText("Nome do item a ser leiloado");

        jLabel2.setText("Valor (inteiro, R$)");

        jTextField2.setToolTipText("Somente números inteiros");

        jButton1.setText("Salvar produto");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Listar produtos");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButtonConsultarVendas.setText("Consultar Vendas");
        jButtonConsultarVendas.addActionListener(this::jButtonConsultarVendasActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 420, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel1)
                                        .addComponent(jTextField1)
                                        .addComponent(jLabel2)
                                        .addComponent(jTextField2)
                                        .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jButtonConsultarVendas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(0, 0, 0)));
        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(jLabelTitulo)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22)
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonConsultarVendas)
                        .addContainerGap(20, Short.MAX_VALUE));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String nome = jTextField1.getText() != null ? jTextField1.getText().trim() : "";
        String valorTxt = jTextField2.getText() != null ? jTextField2.getText().trim() : "";

        if (nome.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Informe o nome do produto.",
                    "Cadastro",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (valorTxt.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Informe o valor do produto.",
                    "Cadastro",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int valor;
        try {
            valor = Integer.parseInt(valorTxt);
            if (valor < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "O valor deve ser um número inteiro positivo.",
                    "Cadastro",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        ProdutosDTO produto = new ProdutosDTO();
        produto.setNome(nome);
        produto.setValor(valor);
        produto.setStatus("A Venda");

        ProdutosDAO dao = new ProdutosDAO();
        boolean ok = dao.cadastrarProduto(produto);

        if (ok) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Cadastro realizado com sucesso!",
                    "Produto salvo",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            jTextField1.setText("");
            jTextField2.setText("");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Não foi possível salvar o produto. Verifique o MySQL, o banco \"leiloes\" e a tabela \"produtos\".",
                    "Falha no cadastro",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        listagemVIEW tela = new listagemVIEW();
        tela.setVisible(true);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButtonConsultarVendasActionPerformed(java.awt.event.ActionEvent evt) {
        vendasVIEW tela = new vendasVIEW();
        tela.setVisible(true);
    }

    public static void main(String args[]) {
        UiTheme.aplicarNimbusSeDisponivel();
        java.awt.EventQueue.invokeLater(() -> new cadastroVIEW().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButtonConsultarVendas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
