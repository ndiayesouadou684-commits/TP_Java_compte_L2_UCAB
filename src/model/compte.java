package model;

public class compte {
    private String numero;
    private double solde;
    private int id_proprietaires;

   public compte(String numero,double solde,int id_proprietaires){
       this.numero = numero;
       this.solde = solde;
       this.id_proprietaires = id_proprietaires;
   }
   public String getNumero(){
       return numero;
   }
   public double getSolde(){
       return solde;
   }
   public int getId_proprietaires(){
       return id_proprietaires;
   }

}
