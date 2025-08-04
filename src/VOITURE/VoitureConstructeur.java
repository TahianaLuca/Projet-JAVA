

package VOITURE;

/**
 *
 * @author Administrator
 */
public class VoitureConstructeur {
   public static String idvoit = "";
   public static String design  = "";
   public static int prix = 0;
   public static int nombre = 0;
   public VoitureConstructeur()
           {
               
           }
    public VoitureConstructeur(String idvoit,String design,int prix,int nombre)
    {
        this.idvoit = idvoit;
        this.design  = design;
        this.prix  = prix;
        this.nombre = nombre;
    }
    public String getidvoit() {return idvoit;}
    public String getdesign() {return design;}
    public int getprix() {return prix;}
    public int getNombre() {return nombre;}
    
    public void SetIdvoit(String a) {this.idvoit = a;}
    public void SetDesign(String b) {this.design = b;}
    public void SetPrix (int c) {this.prix = c;}
    public void SetNombre(int d) {this.nombre = d;}
    
    
}
