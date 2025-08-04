/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VOITURE;
import DB.connexionDB;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.TableModel;
import javax.swing.table.DefaultTableModel;
import java.sql.Date;
        
/**
 *
 * @author Administrator
 */
public class VoitureModel {
    Connection con = null;
    Statement st = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    String idvoit = "";
    String design = "";
    int prix = 0;
    int nombre  = 0 ;
    Date dateAchat;
   
  public void ListerVoitureModel(JTable tablevoiture) throws SQLException
  {
      DefaultTableModel voiture = new DefaultTableModel();
      voiture.addColumn("Idvoiture");
      voiture.addColumn("Design");
      voiture.addColumn("Prix");
      voiture.addColumn("Nombre");
      String sql = "SELECT * FROM voiture";
      con = connexionDB.getConnection();
      st = con.createStatement();
      rs = st.executeQuery(sql);
      while(rs.next())
      {
          idvoit = rs.getString("idvoit");
          design = rs.getString("design");
          prix = rs.getInt("prix");
          nombre = rs.getInt("nombre");
          voiture.addRow(new Object[] {idvoit,design,prix,nombre});
      }
      tablevoiture.setModel(voiture);
  }
  public void AjouterVoitureModel(String idvoit,String design ,int prix,int nombre) throws SQLException
  {
     String sql = "INSERT INTO voiture VALUES(?,?,?,?)" ;
     con = connexionDB.getConnection();
     pst = con.prepareStatement(sql);
     pst.setString(1, idvoit);
     pst.setString(2, design);
     pst.setInt(3, prix);
     pst.setInt(4, nombre);
     int row = pst.executeUpdate();
     if (row>0)
     {
         System.out.println("Ajout avec succes");
     }
     else
     {
         System.out.println("Echec de l ajout");
         
     }
  }
  public void ModifierVoitureModel(String idvoit,String design ,int prix,int nombre) throws SQLException
  {
      con = connexionDB.getConnection();
      String sql = "UPDATE voiture set design=? , prix=? ,nombre=? WHERE idvoit=?";
      pst = con.prepareStatement(sql);
      pst.setString(1,design);
      pst.setInt(2, prix);
      pst.setInt(3, nombre);
      pst.setString(4, idvoit);
      int rows = pst.executeUpdate();
      if(rows>0)
      {
          System.out.println("Modification avec succes");
      }
      else
      {
          System.out.println("Echec de modification");
          
      }
  }
  public void SupprimerVoitureModel(String a) throws SQLException
  {
      con = connexionDB.getConnection();
     String sql = "DELETE FROM voiture WHERE idvoit = ?";
     pst = con.prepareStatement(sql);
     pst.setString(1, a);
     int rows  = pst.executeUpdate();
     if (rows>0)
     {
         System.out.println("Suppression avec succes");
     }
     else
     {
         System.out.println("Echec de Suppression");
     }
  }
  public void rechercher(String text,String option,JTable table) throws SQLException
  {
      con = connexionDB.getConnection();
      DefaultTableModel voiture = new DefaultTableModel();
      voiture.addColumn("Idvoiture");
      voiture.addColumn("Design");
      voiture.addColumn("Prix");
      voiture.addColumn("Nombre");
      String sql = "SELECT * FROM voiture WHERE "+option+" LIKE ? ";
      pst = con.prepareStatement(sql);
      pst.setString(1,"%"+text+"%");
      rs = pst.executeQuery();
      while(rs.next())
      {
          idvoit = rs.getString("idvoit");
          design = rs.getString("design");
          prix = rs.getInt("prix");
          nombre = rs.getInt("nombre");
          voiture.addRow(new Object[] {idvoit,design,prix,nombre});
      }
      table.setModel(voiture);
  }
 public void listervoiturequinestpasvendu(JTable tabre,java.util.Date dateA,java.util.Date dateB) throws SQLException
 {
     con = connexionDB.getConnection();
     String sql = "select voiture.idvoit ,voiture.design ,voiture.prix ,voiture.nombre ,achat.dateAchat  from voiture INNER JOIN achat ON voiture.idvoit=achat.idvoit WHERE achat.dateAchat NOT BETWEEN ? AND ?";
     DefaultTableModel tabli = new DefaultTableModel();
     tabli.addColumn("idvoit ");
     tabli.addColumn("design");
     tabli.addColumn("prix");
     tabli.addColumn("nombre");
     tabli.addColumn("dateAchat");
     pst = con.prepareStatement(sql);
     java.sql.Date dateAsql = new java.sql.Date(dateA.getTime());
     java.sql.Date dateBsql = new java.sql.Date(dateB.getTime());
     pst.setDate(1,dateAsql );
     pst.setDate(2,dateBsql);
     rs = pst.executeQuery();
     while(rs.next())
     {
         idvoit = rs.getString("idvoit");
         design = rs.getString("design");
         prix = rs.getInt("prix");
         nombre  = rs.getInt("nombre");
         dateAchat = rs.getDate("dateAchat");
         tabli.addRow(new Object[] {idvoit,design,prix,nombre,dateAchat});
         
         
     }
     tabre.setModel(tabli);
 
  

}
}

    

