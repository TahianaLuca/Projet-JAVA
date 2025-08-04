/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VOITURE;
import com.toedter.calendar.JDateChooser;
import javax.swing.JTable;
import java.sql.*;

/**
 *
 * @author Administrator
 */
public class VoitureControlleur {
    VoitureModel voitModel = new VoitureModel();
    public void Listervoiture(JTable tablevoiture) throws SQLException
    {
       voitModel.ListerVoitureModel(tablevoiture);
       
    }
    public void AjouterVoitureController(String idvoit,String design,int prix,int nombre) throws SQLException
    {
        voitModel.AjouterVoitureModel(idvoit, design, prix, nombre);
    }
    public void ModifierVoitureController(String idvoit,String design,int prix,int nombre) throws SQLException
    {
        voitModel.ModifierVoitureModel(idvoit, design, prix, nombre);
    }
    public void SupprimerVoitureControl(String a) throws SQLDataException
    {
        try {
            voitModel.SupprimerVoitureModel(a);
        } catch (SQLException ex) {
            System.getLogger(VoitureControlleur.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void listerpardate(JTable tab, java.util.Date dateA, java.util.Date dateB) throws SQLException
    {
        voitModel.listervoiturequinestpasvendu(tab, dateA, dateB);
    }

   
}
