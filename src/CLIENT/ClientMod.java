package CLIENT;
import DB.connexionDB;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import javax.swing.*;
import CLIENT.constructeurClient;
public class ClientMod  
{
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        String id = "";
        String nom = "";
        String email = "";
        PreparedStatement pst = null;
    public void loadData(javax.swing.JTable TableCli) throws SQLException
    {
        DefaultTableModel tab = new DefaultTableModel();
        tab.addColumn("idcli");
        tab.addColumn("nom");
        tab.addColumn("email");
        con = connexionDB.getConnection();
         if (con != null)
         {
             st = con.createStatement();
             String sql = "select * from client";
             rs = st.executeQuery(sql);
          while(rs.next())
             {
                 id = rs.getString("idcli");
                 nom = rs.getString("nom");
                 email = rs.getString("email");
                 tab.addRow(new Object[]{id,nom,email});
             }
             TableCli.setModel(tab);
         }   
    }
    public void  AjoterClientModel(String id,String nom,String email) throws SQLException
    {
        if (id.isEmpty()|| nom.isEmpty() || email.isEmpty())
        {
            System.out.println("Remplir les champs");
        }
        else
        {
                con = connexionDB.getConnection();
                if (con != null)
                {
                    String sql = "INSERT INTO Client(idcli,nom,email) VALUES(?,?,?)";
                     pst = con.prepareStatement(sql);
                     pst.setString(1, id);
                     pst.setString(2, nom);
                     pst.setString(3,email);
                     int rows = pst.executeUpdate();
                     if (rows > 0)
                     {
                         System.out.println("Ajout avec succes");
                     }
                     else
                     {
                         System.out.println("Echec de l ajout ");
                     }
                }
                
        }
    }
    public String recupererNom(String idcli) throws SQLException
    {
        String a = null;
        con = connexionDB.getConnection();
        String sql = "SELECT nom from client where idcli = ?";
        pst = con.prepareStatement(sql);
        pst.setString(1, idcli);
        rs = pst.executeQuery();
        while(rs.next())
        {
            a = rs.getString("nom");
        }
        return a;
        
    }
     public String recupererEmail(String idcli) throws SQLException
    {
        String a = null;
        con = connexionDB.getConnection();
        String sql = "SELECT email from client where idcli = ?";
        pst = con.prepareStatement(sql);
        pst.setString(1, idcli);
        rs = pst.executeQuery();
        while(rs.next())
        {
            a = rs.getString("email");
        }
        return a;
        
    }
   public void ModifierClient(String id,String nom,String email) throws SQLException
   {
       con = connexionDB.getConnection();
       String sql = "UPDATE client SET nom=? , email=? WHERE idcli=?";
       pst = con.prepareStatement(sql);
       pst.setString(1,nom );
       pst.setString(2, email);
       pst.setString(3, id);
       int rows  = pst.executeUpdate();
       if (rows>0)
       {
            System.out.println("Modification avec succes");
           
       }
       else
       {
            System.out.println("Echec de Modification ");
       }
       
       
}
   public void SupprimerModelClient(String id) throws SQLException
   {
       con = connexionDB.getConnection();
       String sql = "DELETE FROM client WHERE idcli=?";
       pst = con.prepareStatement(sql);
       pst.setString(1,id );
        int rows = pst.executeUpdate();
                     if (rows > 0)
                     {
                         System.out.println("Suppression avec succes");
                     }
                     else
                     {
                         System.out.println("Echec de suppression ");
                     }
   }
   public void recherche(String text ,String option,javax.swing.JTable TableCli) throws SQLException
  {
        DefaultTableModel tab = new DefaultTableModel();
        tab.addColumn("idcli");
        tab.addColumn("nom");
        tab.addColumn("email");
      con = connexionDB.getConnection();
      String sql = "SELECT * from client where "+option+" like ? ";
      pst = con.prepareStatement(sql);
    /*  pst.setString(1, option);*/
      pst.setString(1, "%"+text+"%");
      rs = pst.executeQuery();
      while(rs.next())
      {
                 id = rs.getString("idcli");
                 nom = rs.getString("nom");
                 email = rs.getString("email");
                 tab.addRow(new Object[]{id,nom,email});
      }
      TableCli.setModel(tab);
      
  }
   public void recupererDate(JComboBox ty) throws SQLException
   {
           con = connexionDB.getConnection();
        String sql = "SELECT dateAchat from achat where idcli = ?";
        pst = con.prepareStatement(sql);
        constructeurClient cons = new constructeurClient();
        if(cons.getId().isEmpty())
        {
            
        }
        else
        {
        pst.setString(1, cons.getId());
        rs = pst.executeQuery();
        while(rs.next())
        {
            
            java.util.Date resultclient = rs.getDate("dateAchat");
            ty.addItem(resultclient);
            System.out.println(cons.getId());
        }
            
        }
        

   }
   
   
   
}

   
   
  
            
                     
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                             
                
           
        
    
    


