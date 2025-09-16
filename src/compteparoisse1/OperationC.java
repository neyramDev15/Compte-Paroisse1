/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compteparoisse1;
import java.util.Date;

/**
 *
 * @author HP
 */
public class OperationC {
    private TypeOperation type;
    private String motif;
    private double montant;
    private String date;
    
//Constructeur
public OperationC(TypeOperation type, String date, String motif, double montant1){
      this.type=type;
      this.motif=motif;
      this.date = date;
      this.montant= montant;
}
//setter pour modifier le montant plus tard
    public void setMontant(double montant) {
    if(montant>=0){//pas de montant négatif
        this.montant=montant;

    }else{
        throw new IllegalArgumentException("Le montant ne doit pas etre negative.");

    }
    }
    //Getters
    public TypeOperation getType() {
        return type;
    }
    public String getMotif() {
        return motif;
    }
    public String getDate() {
        return date;
    }
    public double getMontant() {
        return montant;
    }
    
    @Override
    public String toString(){
        return date+": "+motif+" - "+type+" - "+montant+" -";
    }
    





}


