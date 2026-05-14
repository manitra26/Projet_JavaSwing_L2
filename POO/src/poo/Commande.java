/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author Manuël
 */
public class Commande {
    private String id;
    private String fournisseur;

    // Getters et setters correctement implémentés
    public String getId() {
        return id;
    }
    
    public String getFournisseur() {
        return fournisseur;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public void setFournisseur(String fournisseur) {
        this.fournisseur = fournisseur;
    }

    // Méthode main pour tester la classe
    public static void main(String[] args) {
        // Création d'un objet Commande
        Commande commande = new Commande();
        
        // Utilisation des setters
        commande.setId("commande 001");
        commande.setFournisseur("RANGITASOA");
        
        // Utilisation des getters
        System.out.println("ID Commande: " + commande.getId());
        System.out.println("Fournisseur: " + commande.getFournisseur());
    }
}


