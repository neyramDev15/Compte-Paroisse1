/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compteparoisse1;

/**
 *
 * @author HP
 */
public enum TypeOperation {
    
    ENTREE,
    SORTIE;
    
    @Override
    public String toString() {
        // Pour afficher  dans la combo
        switch (this) {
            case ENTREE: return "Entrée";
            case SORTIE: return "Sortie";
            default: return super.toString();
        }
    }
}

    

