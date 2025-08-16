

import ma.projet.Developpeur;
import ma.projet.Manager;
import ma.projet.Personne;
import ma.projet.Utils;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");


        List<Personne> equipe = new ArrayList<>();
        equipe.add(new Developpeur("Ali", 2000));
        equipe.add(new Manager("Hamid",      3000));
        equipe.add(new Developpeur("Hanane", 2200));

        // Affiche chaque personne via la méthode générique
        Utils.listerPersonnes(equipe);
    }


}