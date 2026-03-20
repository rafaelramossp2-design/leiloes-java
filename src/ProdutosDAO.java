import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutosDAO {

    /** Último erro da operação de listagem (para exibir na tela). */
    private String ultimoErroListagem;

    public String getUltimoErroListagem() {
        return ultimoErroListagem;
    }

    public boolean cadastrarProduto(ProdutosDTO produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
        Connection conn = new conectaDAO().connectDB();
        if (conn == null) {
            return false;
        }
        try (Connection c = conn; PreparedStatement pstm = c.prepareStatement(sql)) {
            pstm.setString(1, produto.getNome());
            pstm.setInt(2, produto.getValor());
            pstm.setString(3, produto.getStatus());
            return pstm.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar produto: " + e.getMessage());
            return false;
        }
    }

    public List<ProdutosDTO> listarProdutos() {
        ultimoErroListagem = null;
        List<ProdutosDTO> lista = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos ORDER BY id DESC";
        Connection conn = new conectaDAO().connectDB();
        if (conn == null) {
            ultimoErroListagem = "Não foi possível conectar ao MySQL. Verifique se o servidor está ativo e se o banco \"leiloes\" existe.";
            return lista;
        }
        try (Connection c = conn; PreparedStatement pstm = c.prepareStatement(sql); ResultSet rs = pstm.executeQuery()) {
            while (rs.next()) {
                ProdutosDTO p = new ProdutosDTO();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setValor(rs.getInt("valor"));
                p.setStatus(rs.getString("status"));
                lista.add(p);
            }
        } catch (SQLException e) {
            ultimoErroListagem = "Erro ao consultar produtos: " + e.getMessage();
            System.err.println(ultimoErroListagem);
        }
        return lista;
    }
}
