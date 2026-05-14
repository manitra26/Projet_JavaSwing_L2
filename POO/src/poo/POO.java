/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poo;

/**
 *
 * @author Manuël
 */
public class POO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Client client1 = new Client(1, "RAKOTO", "jean@email.com", 1250.75);
        Client client2 = new Client(2, "RIJA", "sophie@email.com", 3200.50);
        
        client1.afficherInfos(); // miappel an leh méthode ao ambany
        System.out.println("--------------------");
        client2.afficherInfos();
    }
    
}

class Client { 
    // Attributs 
    private int id; 
    private String nom; 
    private String email; 
    private double soldeCompte; 
 
     
    public Client(int id, String nom, String email, double soldeInitial) { 
        this.id = id; 
        this.nom = nom; 
        this.email = email; 
        this.soldeCompte = soldeInitial; 
    } 
    // Méthodes 
    public void afficherInfos() { 
        System.out.println("Client num:" + id); 
        System.out.println("Nom: " + nom); 
        System.out.println("Email: " + email); 
        System.out.println("Solde: " + soldeCompte + "  Ariary"); 
    } 
}
