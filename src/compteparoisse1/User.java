/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compteparoisse1;

/**
 *
 * @author HP
 */
public class User {
    
    private String nom;
    private String prenom;
    private String fonction;
    private String motDePasse;

//Constructeur
    public User(String nom, String prenom, String fonction, String motDePasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.fonction = fonction;
        this.motDePasse = motDePasse;
    }

//Guetter
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getFonction() {
        return fonction;
    }

//Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setfonction(String telephone){
        this.fonction = fonction;
    }
    
    @Override
    public String toString(){
        return nom+""+prenom+"(" +fonction+")";
    }

//Vérification Mot de passe
    public boolean verifierMotDePasse(String motDePasse) {
        return this.motDePasse.equals(motDePasse);
    }

/*Changer Mot de passe
    public void changerDeMotDePasse(String ancien,String nouveau) {
        if(this.motDePasse.equals(ancien)){
            this.motDePasse = nouveau;
        }else{
            System.out.println("Ancien mot de passe incorrecte !");**/
        }
    




