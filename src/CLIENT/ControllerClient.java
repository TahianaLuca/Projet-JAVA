/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CLIENT;

import java.sql.SQLException;
import javax.swing.JTable;

public class ControllerClient {
     
    ClientMod com = new ClientMod();
    public void ListerClientControl(JTable clientTable) throws SQLException
    {
        com.loadData(clientTable);
    }
    public void AjouterClient(String id, String nom, String email) throws SQLException
    {
        com.AjoterClientModel( id, nom, email) ;
    }
    public void ModifierClientController (String id, String nom, String email) throws SQLException
    {
        com.ModifierClient(id, nom, email);
    }
    public void SupprimerClientController(String id) throws SQLException
    {
        com.SupprimerModelClient(id);
        
    }
}
