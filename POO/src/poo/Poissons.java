/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author Manuël
 */
public class Poissons {
     void manger() {
        System.out.println("manger !!");
        
    }
     
     
     
}

class Thon extends Poissons {
    void griller() {
        System.out.println("griller !");
    }
}

class TestPoissons {
    public static void main(String[] args) {
        Thon monThon = new Thon();
        
        monThon.manger();  // Méthode héritée de Poissons
        monThon.griller(); // Méthode spécifique à Thon
    }
}