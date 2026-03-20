import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Estilos reutilizáveis para as telas Swing (NetBeans / projeto leilões).
 */
public final class UiTheme {

    public static final Color BG = new Color(245, 247, 250);
    public static final Color PRIMARY = new Color(46, 125, 50);
    public static final Color PRIMARY_DARK = new Color(27, 94, 32);
    public static final Color ACCENT = new Color(25, 118, 210);
    public static final Color TEXT_MUTED = new Color(80, 90, 100);

    private UiTheme() {
    }

    public static void aplicarNimbusSeDisponivel() {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    return;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ignored) {
        }
    }

    public static void estilizarJanela(JFrame frame, String titulo) {
        frame.setTitle(titulo);
        frame.getContentPane().setBackground(BG);
    }

    public static void estilizarTitulo(JLabel label) {
        label.setFont(label.getFont().deriveFont(Font.BOLD, 20f));
        label.setForeground(PRIMARY_DARK);
        label.setBorder(new EmptyBorder(0, 0, 12, 0));
    }

    public static void estilizarRotulo(JLabel label) {
        label.setForeground(TEXT_MUTED);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 12f));
    }

    public static void estilizarCampo(JTextField field) {
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 220)),
                new EmptyBorder(8, 10, 8, 10)));
        field.setFont(field.getFont().deriveFont(13f));
    }

    public static void estilizarBotaoPrimario(JButton btn) {
        btn.setOpaque(true);
        btn.setBackground(PRIMARY);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(btn.getFont().deriveFont(Font.BOLD, 13f));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
    }

    public static void estilizarBotaoSecundario(JButton btn) {
        btn.setOpaque(true);
        btn.setBackground(ACCENT);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(btn.getFont().deriveFont(Font.BOLD, 13f));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
    }

    public static void estilizarTabela(JTable table, JScrollPane scroll) {
        table.setRowHeight(26);
        table.setShowGrid(true);
        table.setGridColor(new Color(230, 235, 240));
        table.setSelectionBackground(new Color(200, 230, 201));
        table.setSelectionForeground(Color.BLACK);
        table.getTableHeader().setFont(table.getTableHeader().getFont().deriveFont(Font.BOLD, 12f));
        table.getTableHeader().setBackground(new Color(236, 239, 244));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(210, 218, 226)));
        scroll.getViewport().setBackground(Color.WHITE);
    }

    public static void painelComMargem(JComponent c, int pad) {
        c.setBorder(new EmptyBorder(pad, pad, pad, pad));
    }
}
