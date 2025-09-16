/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compteparoisse1;

/**
 *
 * @author HP
 */
public class UserLien {
    
    public static User login(String nom, String prenom, String motDePasse, String fonction) {
        User u = AppData.getInstance().findUser(nom, prenom);
        if (u == null) return null;
        if (!u.verifierMotDePasse(motDePasse)) return null;
        
        if (!u.getFonction().equalsIgnoreCase(fonction)) return null;
        return u;
    }
    
}
