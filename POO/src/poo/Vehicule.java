/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author Manuël
 */
public abstract class Vehicule {
     protected String marque;
    
    public Vehicule(String marque) {
        this.marque = marque;
    }
    
    public abstract void seDeplacer();

    public void afficherMarque() {
        System.out.println("Marque : " + marque);
    }
}

class Voiture extends Vehicule {
    public Voiture(String marque) {
        super(marque);
    }

    @Override
    public void seDeplacer() {  // Harmonisation de la méthode
        System.out.println("La voiture " + this.marque + " roule sur 4 roues.");
    }
}
// Classe de test
class TestVehicule {
    public static void main(String[] args) {
        Vehicule maVoiture = new Voiture("Peugeot");
        maVoiture.afficherMarque();
        maVoiture.seDeplacer();
    }
}