import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectaDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/leiloes?useSSL=false&serverTimezone=America/Sao_Paulo&allowPublicKeyRetrieval=true";

    public Connection connectDB() {
        try {
            return DriverManager.getConnection(URL, "root", "");
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao MySQL: " + e.getMessage());
            return null;
        }
    }
}
