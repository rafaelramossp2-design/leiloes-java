import java.sql.Connection;
import java.sql.DriverManager;

public class conectaDAO {

    public Connection connectDB(){

        Connection conn = null;

        try{

            String url = "jdbc:mysql://localhost:3306/leiloes";
            String user = "root";
            String password = "";

            conn = DriverManager.getConnection(url,user,password);

        }catch(Exception e){
            System.out.println(e);
        }

        return conn;
    }

}