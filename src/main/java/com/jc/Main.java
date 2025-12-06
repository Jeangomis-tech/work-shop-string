package com.jc;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /**
         * Exercice 1: Retourne la longueur d'une chaîne
         * Exemple: longueurChaine("Bonjour") → 7
         */

        Main main = new Main();
        System.out.println(longueurChaine("Bonjour la famille"));
    }
    public static int longueurChaine(String texte) {

        int longueur = texte.length();
        return longueur;
    }
}