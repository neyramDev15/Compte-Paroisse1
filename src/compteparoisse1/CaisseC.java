/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compteparoisse1;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author HP
 */
public class CaisseC {
    
    int id;
    String titre;
    double soldeTotal;
    private List<Operation> operations;
//constucteur
    public CaisseC(int id, String titre, double soldeTotal, List<Operation> operations) {
        this.id = id;
        this.titre = titre;
        this.soldeTotal = soldeTotal;
        this.operations = new ArrayList<>();
    }

//Fonction lecture (getters)
    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }
    public List<Operation> getOperations() {
        return operations;
    }

//Ajouter une opération
    public void ajouterOperations(Operation op){
        operations.add(op);
    }

//obtenir le solde calculé automatiquement
    public double getSoldeTotal() {
        double solde=0;
        for (Operation op : operations) {
            if(op.getType()==TypeOperation.ENTREE){
                solde +=op.getMontant();
            }else if (op.getType()== TypeOperation.SORTIE){
                solde -=op.getMontant();
            }
        }
        return solde;
    }
}





