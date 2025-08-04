/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ACHAT;
import java.util.Date;

/**
 *
 * @author Administrator
 */
public class achatConstructeur {


private static String numAchat = "";
private static String idcli = "";
private static String idvoit = "";
private static Date dateAchat ;
private static int quantite = 0;
private static int stock = 0;
private static int difference = 0;
private static Date dateA;
private static Date dateB;
private static int RecetteTotal = 0;
    public achatConstructeur()
    {
        
    }
    public achatConstructeur(String numAchat,String idcli,String idvoit,Date dateAchat,int quantite,int stock,int difference,Date dateA,Date dateB,int RecetteTotal)
    {
        this.numAchat = numAchat;
        this.idcli = idcli;
        this.idvoit = idvoit;
        this.dateAchat = dateAchat;
        this.quantite = quantite;
        this.stock = stock;
        this.difference = difference;
        this.dateA = dateA;
        this.dateB = dateB;
        this.RecetteTotal = RecetteTotal;
        
}
    public String getnumAchat(){return numAchat;}
    public String getidcli(){return idcli;}
    public String getidvoit(){return idvoit;}
    public Date getDateAchat(){return dateAchat;}
    public int getquantite(){return quantite;}
    public int getstock(){return stock;}
    public int getDifference(){return difference;}
    public Date getDateA(){return dateA;}
    public Date getDateb(){return dateB;}
    public int getRecetteTotal() {return RecetteTotal;}
    
    public void setnumAchat(String numAchat){this.numAchat = numAchat;}
    public void setidcli(String idcli){this.idcli = idcli;}
    public void setidvoit(String idvoit){this.idvoit = idvoit;}
    public void setdateAchat(Date dateAchat){this.dateAchat = dateAchat;}
    public void setquantite (int quantite){this.quantite = quantite;}
    public void setStock (int stock){this.stock= stock;}
    public void setDifference (int Diff){this.difference = Diff;}
    public void setdateA(Date dateA){this.dateA = dateA;}
    public void setdateB(Date dateA){this.dateB = dateB;}
    public void setRecetteTotal(int a) {this.RecetteTotal = a;}
    
    
        
    
}
