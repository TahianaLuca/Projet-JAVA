/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GENERERPDF;

import DB.connexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Administrator
 */
public class GenererPdfModel {
   private String nomClient;
    private String emailClient;
    private java.util.Date dateAchat;
    private List<LignesFacture> lignesFacture;
    private double sousTotal; 
    private double grandTotal;
    
    public GenererPdfModel(String nomClient,String emailClient,java.util.Date dateAchat)
    {
        this.nomClient = nomClient;
        this.emailClient = emailClient;
        this.dateAchat = dateAchat;
        this.lignesFacture = new ArrayList<>();
        sousTotal = 0;
        grandTotal = 0;
        Connection con = null;
        Statement st  = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
    }

    

        public void LigneFacture(String numAchat) throws SQLException {
            LignesFacture facture = new LignesFacture();
           try(Connection con = connexionDB.getConnection();
             
            PreparedStatement pst = con.prepareStatement("SELECT c.nom, c.email, v.design, a.quantite, v.prix, (a.quantite * v.prix) AS "
                    + " total, a.date FROM achat a JOIN client ON c.idcli = a.idcli  "
                    + "JOIN voiture v ON v.idvoit = a.idvoit WHERE a.idcli = ? AND a.dateAchat =  ?"))
            {
               pst.setString(1, numAchat);
               ResultSet rs = pst.executeQuery();
               while(rs.next()){
                   facture.clientNom = rs.getString("nom");
               }
           }
           
            
            
        
    }
    
    
    
}
