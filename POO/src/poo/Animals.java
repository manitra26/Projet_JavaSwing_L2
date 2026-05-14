/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author Manuël
 */
public interface Animals {
     void manger();
     
}

class Chien implements Animals {
    @Override
    public void manger() {
        System.out.println("l'animaux mangent des nourritures.");
    }
}


class Main {
    public static void main(String[] args) {
        Animals monChien = new Chien();
        monChien.manger();  // Affiche: Je mange la nourriture.
    }
}