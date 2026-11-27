package model;

public class compte {
    private String numero;
    private double solde;
    private int proprietaires_id;

   public compte(String numero,double solde,int proprietaires_id
   ){
       this.numero = numero;
       this.solde = solde;
       this.proprietaires_id = proprietaires_id;
   }
   public String getNumero()
   {
       return numero;
   }
   public double getSolde(){
       return solde;
   }
   public int getProprietaires_id() {

       return proprietaires_id;

   }
}
