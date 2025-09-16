/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compteparoisse1;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class AppData {

    private static final AppData instance = new AppData();
    private final List<User> users= new ArrayList<>();
    private AppData(){
        users.add(new User("GNASSOUNOU","Denise","Admin","Admin123"));
        users.add(new User("SODJI","Jean","Secrétaire","Secre123"));
    }
    
    public static AppData getInstance(){
        return instance;
    }
    
    public void addUser(User u){
        users.add(u);
    }
    public User findUser(String nom, String prenom){
        for(User u: users){
            if(u.getNom().equalsIgnoreCase(nom)&&u.getPrenom().equalsIgnoreCase(prenom)){
                return u;
            }
        }
        return null;
    }
}


