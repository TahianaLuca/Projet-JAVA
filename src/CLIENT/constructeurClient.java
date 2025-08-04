package CLIENT;

public class constructeurClient {
   private static String id = "";
   private static  String nom = "" ;
   private static String email = "";
   public constructeurClient()
   {
       
   }
   public constructeurClient(String id,String nom ,String email)
   {
       this.id = id;
       this.nom = nom;
       this.email = email;
   }
   public String getId() {
       return id;
       
   }
    public String getNom() {
       return nom;
       
   }
     public String getEmail() {return email; }
       
     public void setId(String id) { this.id = id ; }
     
      public void setNom(String nom) { this.nom = nom ; }
     
       public void setEmail(String email){ this.email = email ; }
     
          
   }
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
           
   
   

