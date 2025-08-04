
package DB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class connexionDB {
    private static final String URL =  "jdbc:mysql://localhost:3306/voiture";
    private static final String USR =  "root";
    private static final String PASSWORD =  "";
    public static Connection getConnection()
      {
          Connection con = null;
          try
          {
              Class.forName("com.mysql.cj.jdbc.Driver");
              con = DriverManager.getConnection(URL,USR,PASSWORD);
              System.out.println("Connexion reussite");
          }
          catch(ClassNotFoundException e)
          {
              System.out.println("NO DRIVER JDBC");
              e.printStackTrace();
          }
          catch (SQLException e)
          {
              System.out.println("Erreur SQL");
              e.printStackTrace();
              
          }
          return con;
          
      }
      public static void main (String[] args)
      {
          Connection con = getConnection();
          if (con != null)
          {
              System.out.println("Connexion reussite");
              
          }
          else
          {
               System.out.println("Connexion echoue");
          }
      }
     
   
    
}
