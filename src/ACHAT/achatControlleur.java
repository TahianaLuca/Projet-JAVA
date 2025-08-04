/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ACHAT;
import javax.swing.*;
import java.sql.*;
import ACHAT.AchatModel;
import java.util.Date;
/**
 *
 * @author Administrator
 */
public class achatControlleur {
    AchatModel model = new AchatModel();
    public void ListerAchatControl(JTable tab) throws SQLException
    {
        model.ListerAchatModel(tab);
    }
    public void ajouterAchatController(String numAchat,String idcli,String idvoit,Date dateAchat,int quantite) throws SQLException
    {
        model.ajouterAchatModel(numAchat, idcli, idvoit, dateAchat, quantite);
    }
    public void modifierAchatControlleur(String numAchat,String idcli,String idvoit,Date dateAchat,int quantite) throws SQLException
    {
        model.ModifierAchat(numAchat, idcli, idvoit, dateAchat, quantite);
    }
    public void supprimerAchatControlleur(String num) throws SQLException
    {
        model.SupprimerAchat(num);
    }
    public void getStockControl(String a) throws  SQLException
    {
        model.getStockVoitureModel(a);
    }
    public void UpdateDifferenceControl(int a ,String idvoit) throws SQLException
    {
        model.UpdateStockVoiture(a, idvoit);
    }
    
    
}
