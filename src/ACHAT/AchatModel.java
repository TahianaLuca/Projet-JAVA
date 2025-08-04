/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ACHAT;
import javax.swing.*;
import java.sql.*;
import DB.connexionDB;
import java.util.Date;
import javax.swing.table.DefaultTableModel;
import ACHAT.achatConstructeur;
import ACHAT.achatConstructeur;
/**
 *
 * @author Administrator
 */
public class AchatModel {
    Connection con = null;
    Statement st  = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    String numAchat = "";
    String idcli = "";
    String idvoit = "";
    Date dateAchat;
    int quantite = 0;
    int annee = 0;
    int mois = 0;
    int somme = 0;
    int total = 0;
    achatConstructeur achat = new achatConstructeur();
    
    
    public void ListerAchatModel(JTable achattab) throws SQLException
    {
        DefaultTableModel mod = new DefaultTableModel();
        mod.addColumn("numAchat");
        mod.addColumn("idcli");
        mod.addColumn("idvoit");
        mod.addColumn("dateAchat");
        mod.addColumn("quantite");
        con = connexionDB.getConnection();
        String sql = "SELECT * FROM achat";
        st = con.createStatement();
        rs = st.executeQuery(sql);
        while(rs.next())
        {
            numAchat = rs.getString("numAchat");
            idcli = rs.getString("idcli");
            idvoit = rs.getString("idvoit");
            
            
            dateAchat = rs.getDate("dateAchat");
            java.sql.Date datesql = new java.sql.Date(dateAchat.getTime());
            System.out.println(datesql);
            quantite = rs.getInt("quantite");
            mod.addRow(new Object[] {numAchat,idcli,idvoit,dateAchat,quantite});
        }
        achattab.setModel(mod);
    }
    public void ajouterAchatModel(String numAchat,String idcli,String idvoit,Date dateAchat,int quantite) throws SQLException
    {
        con = connexionDB.getConnection();
        String sql = "INSERT INTO achat VALUES(?,?,?,?,?)";
        pst = con.prepareStatement(sql);
        pst.setString(1, numAchat);
        pst.setString(2, idcli);
        pst.setString(3, idvoit);
        java.sql.Date datesql = new java.sql.Date(dateAchat.getTime());
        pst.setDate(4, datesql);
        pst.setInt(5, quantite);
        pst.executeUpdate();   
    }
    public void recupererIdclientModel(JComboBox idcli) throws SQLException
    {
        
        con = connexionDB.getConnection();
        String sql = "SELECT idcli from client";
        pst = con.prepareStatement(sql);
        rs = pst.executeQuery();
        while(rs.next())
        {
            
            String resultclient = rs.getString("idcli");
            idcli.addItem(resultclient);
        }
        
        
        
    }
    public void recupererIdvoitureModel(JComboBox idcli) throws SQLException
    {
        con = connexionDB.getConnection();
        String sql = "SELECT idvoit from voiture";
        pst = con.prepareStatement(sql);
        rs = pst.executeQuery();
        while(rs.next())
        {
            
            String resultclient = rs.getString("idvoit");
            idcli.addItem(resultclient);
        }
        
        
        
    }
    public void ModifierAchat(String numAchat,String idcli,String idvoit,Date dateAchat,int quantite) throws  SQLException
    {
        con = connexionDB.getConnection();
        String sql = "UPDATE achat SET idcli=? ,quantite =? ,idvoit=? , dateAchat=? WHERE numAchat=? ";
        pst = con.prepareStatement(sql);
        java.sql.Date datesql = new java.sql.Date(dateAchat.getTime());
        pst.setString(1, idcli);
        pst.setInt(2, quantite);
        pst.setString(3, idvoit);
        pst.setDate(4, datesql);
        pst.setString(5, numAchat);
        int res = pst.executeUpdate();
    }
     
    public void SupprimerAchat(String numAchat) throws  SQLException
    {
        con = connexionDB.getConnection();
        String sql = "DELETE FROM achat where numAchat = ?";
        pst = con.prepareStatement(sql);
        pst.setString(1, numAchat);
        int a  = pst.executeUpdate();
    }
    public void RechercheAchatModel(JTable tab,Date dateA , Date dateB) throws SQLException
    {
        DefaultTableModel tabmod = new DefaultTableModel();
        tabmod.addColumn("numAchat");
        tabmod.addColumn("idclient");
        tabmod.addColumn("idvoiture");
        tabmod.addColumn("Date Achat");
        tabmod.addColumn("quantite");
        con = connexionDB.getConnection();
        String sql = "SELECT * FROM achat where dateAchat BETWEEN ? AND ?";
        java.sql.Date datesqlA;
        datesqlA = new java.sql.Date(dateA.getTime());
        java.sql.Date datesqlB  = new java.sql.Date(dateB.getTime());
        pst = con.prepareStatement(sql);
        pst.setDate(1, datesqlA);
        pst.setDate(2, datesqlB);
        rs = pst.executeQuery();
        while(rs.next())
        {
            numAchat = rs.getString("numAchat");
            idcli = rs.getString("idcli");
            idvoit = rs.getString("idvoit");
            dateAchat = rs.getDate("dateAchat");
            java.sql.Date datesql = new java.sql.Date(dateAchat.getTime());
            System.out.println(datesql);
            quantite = rs.getInt("quantite");
            tabmod.addRow(new Object[] {numAchat,idcli,idvoit,dateAchat,quantite});
        }
        tab.setModel(tabmod);
        
    }
    public void getStockVoitureModel(String a) throws SQLException
    {
        con = connexionDB.getConnection();
        String sql  = "SELECT nombre from voiture where idvoit = ? ";
        pst = con.prepareStatement(sql);
        pst.setString(1, a);
        rs = pst.executeQuery();
        while(rs.next())
        {
            achat.setStock(rs.getInt("nombre"));
        }
        
    }
    
    public boolean VerifiernumAchatModel() throws SQLException
    {
        boolean a = false;
        con = connexionDB.getConnection();
        String sql = "SELECT numAchat from achat ";
        pst   = con.prepareStatement(sql);
        rs = pst.executeQuery();
        while(rs.next())
        {
            
            if(achat.getnumAchat().equals(rs.getString("numAchat")))
            {
                a = true;
               break;
            }
            else
            {
                
                a = false;
            }
            
        }
        
        return a;
        
    }
    
    
    
    
    public void UpdateStockVoiture(int a,String idvoit) throws SQLException
    {
        con = connexionDB.getConnection();
        String sql = "UPDATE voiture set nombre = ? WHERE idvoit = ?";
        pst = con.prepareStatement(sql);
        pst.setInt(1, a);
        pst.setString(2, idvoit);
        int q = pst.executeUpdate();
        
    }
    public void RecetteTotal(JTable tab) throws SQLException
    {
        DefaultTableModel tabmodel = new DefaultTableModel();
        tabmodel.addColumn("Annee");
        tabmodel.addColumn("Mois");
        tabmodel.addColumn("Recette");
        
        con = connexionDB.getConnection();
        String sql = "select YEAR(achat.dateAchat) as dateA , MONTH(achat.dateAchat) as moisA ,SUM(achat.quantite*voiture.prix) as total FROM achat JOIN voiture ON achat.idvoit=voiture.idvoit GROUP BY YEAR(achat.dateAchat) ,MONTH(achat.dateAchat) ORDER BY dateA,moisA DESC LIMIT 6";
        pst = con.prepareStatement(sql);
        rs = pst.executeQuery();
        while(rs.next())
        {
             annee = rs.getInt("dateA");
             mois = rs.getInt("moisA");
             somme = rs.getInt("total");
             total +=somme;
            tabmodel.addRow(new Object[] {annee,chiifreenmois(mois),somme});
        }
         achat.setRecetteTotal(total);
        tab.setModel(tabmodel);
        
    }
   
    public String chiifreenmois (int a)
    {
        String b ;
        switch (a) {
            case 1: b = "Janvier";
                 break;
            case 2 : b = "Fevrier";
                 break;
            case 3 : b = "Mars";
                 break;
            case 4 : b = "Avril";
                 break;
            case 5 : b = "Mai";
                 break;
            case 6 : b = "Juin";
                 break;
            case 7 : b = "Juillet";
                 break;
            case 8 : b = "Aout";
                 break;
            case 9 : b = "Septembre";
                 break;
            case 10 : b = "Octobre";
                 break;
            case 11 : b = "Novembre";
                 break;
            case 12 : b = "Decembre";
                 break;
            default:
                b = "";
                      
        }
        return b;
    }
    
}
