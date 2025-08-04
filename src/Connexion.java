import java.sql.Connection;    
import java.sql.DriverManager;
import java.sql.SQLException;  
public class Connexion {
    public static Connection getConnection() throws SQLException 
    {
        String url = "jdbc:mysql://localhost:3306/voiture";
        String user = "root";
        String password = "";
        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {
        Connection con = null;
        try {
            System.out.println("Tentative d'obtenir la connexion...");
            con = Connexion.getConnection(); 
            if (con != null) {
                System.out.println("Connexion à la base de données établie avec succès !");
           
            } else {
                System.out.println("Échec de la connexion : l'objet Connection est nul.");
            }
        } catch (SQLException e) {
            System.err.println("Erreur SQL lors de la connexion : " + e.getMessage());
            System.err.println("Code d'erreur: " + e.getErrorCode());
            System.err.println("Vérifiez : MySQL démarré, nom de la base de données, utilisateur/mot de passe.");
        } finally {
            if (con != null) {
                try {
                    con.close();
                    System.out.println("Connexion fermée.");
                } catch (SQLException e) {
                    System.err.println("Erreur lors de la fermeture de la connexion : " + e.getMessage());
                }
            }
        }
    }
}