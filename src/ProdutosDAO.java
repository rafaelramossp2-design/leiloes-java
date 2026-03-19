import java.sql.Connection;
import java.sql.PreparedStatement;

public class ProdutosDAO {

    Connection conn;
    PreparedStatement pstm;

    public void cadastrarProduto(ProdutosDTO_1 objprodutosdto){

        String sql = "insert into produtos(nome,valor,status) values (?,?,?)";

        conn = new conectaDAO().connectDB();

        try{

            pstm = conn.prepareStatement(sql);

            pstm.setString(1,objprodutosdto.getNome());
            pstm.setInt(2,objprodutosdto.getValor());
            pstm.setString(3,objprodutosdto.getStatus());

            pstm.execute();

        }catch(Exception e){
            System.out.println(e);
        }

    }

}