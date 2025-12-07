package com.jc;

import java.util.Arrays;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /**
         * Exercice 1: Retourne la longueur d'une chaîne
         * Exemple: longueurChaine("Bonjour") → 7
         */

//        Main main = new Main();
        System.out.println(longueurChaine("Bonjour la famille"));
        /**
         * Exercice 2: Transforme une chaîne en majuscules
         * Exemple: enMajuscules("bonjour") → "BONJOUR"
         */
        System.out.println(enMajuscules("jean-christophe gomis"));

        /**
         * Exercice 3: Vérifie si une chaîne contient un mot spécifique
         * Exemple: contientMot("Java est génial", "Java") → true
         */

        System.out.println(contientMot(" Je suis informaticien", "suis"));

        /**
         * Exercice 4: Concatène deux chaînes avec un espace entre elles
         * Exemple: concatener("Hello", "World") → "Hello World"
         */
        System.out.println(concatener(" Je vais", "au centre ville"));

        /**
         * Exercice 5: Retourne le premier caractère d'une chaîne
         * Exemple: premierCaractere("Java") → 'J'
         */
        System.out.println(premierCaractere("Je suis informaticien"));

        /**
         * Exercice 6: Inverse une chaîne de caractères
         * Exemple: inverser("Bonjour") → "ruojnoB"
         */

        System.out.println(inverserMaChaine("Je suis informaticien"));
        System.out.println(inverser("Bonjour JC"));

        /**
         * Exercice 7: Compte le nombre d'occurrences d'un caractère
         * Exemple: compterCaractere("Mississippi", 's') → 4
         */

        System.out.println(compterCaractere("Je suis entrain de faire des exercices ", 'a'));

        /**
         * Exercice 8: Vérifie si une chaîne est un palindrome
         * Exemple: estPalindrome("radar") → true
         */
        System.out.println(estPalindrome("radar"));

        /**
         * Exercice 9: Remplace toutes les voyelles par '*'
         * Exemple: remplacerVoyelles("Bonjour") → "B*nj**r"
         */

        System.out.println(remplacerVoyelle("Je vais en vaccances tous les ans"));

        /**
         * Exercice 10: Extrait les initiales d'un nom complet
         * Exemple: extraireInitiales("Jean Paul Sartre") → "JPS"
         */

        System.out.println(extraireInitiales("Jean Paul Sartre"));

        /**
         * Exercice 11: Compte le nombre de mots dans une phrase
         * Exemple: compterMots("Java est un langage") → 4
         */
        System.out.println(compterMots("Java est un langage"));
        /**
         * Exercice 12: Supprime les espaces d'une chaîne
         * Exemple: supprimerEspaces("a b c d") → "abcd"
         */
        System.out.println(supprimerEspaces("a b c d"));
    }
    public static int longueurChaine(String texte) {

        return texte.length();
    }

    public static String enMajuscules(String texte) {

        return texte.toUpperCase();
    }
    public static boolean contientMot(String texte, String mot) {

        return texte.toLowerCase().contains(mot.toLowerCase());
    }

    public static String concatener(String str1, String str2) {

        return  str1 + " " + str2;
    }

    public static char premierCaractere(String texte) {

        return texte.charAt(0);
    }
    public static String inverser(String texte) {

        return new StringBuilder(texte).reverse().toString();
    }
    // Approche recurssive
    public static String inverserMaChaine(String chaine) {
        if (chaine.isEmpty()) {
            return chaine;
        }
        return inverserMaChaine(chaine.substring(1)) + chaine.charAt(0);
    }

    //      APPROCHE SIMPE
//    public static int compterCaractere(String texte, char caractere) {
//      int compteur = 0;
//
//      for(int i = 0; i < texte.length(); i++) {
//          if(texte.charAt(i) == caractere) {
//              compteur++;
//          }
//      }
//      return compteur;
//    }
    //Avec une boucle for-each (plus moderne):
//    public static int compterCaractere(String texte, char ch) {
//
//        int comp = 0;
//
//        for(char c : texte.toCharArray()) {
//            if(c == ch) {
//                comp++;
//            }
//        }
//        return comp;
//    }
//    AVEC LES STREAMS (Java 8+):

    public static int compterCaractere(String texte, char ch) {

        return (int)texte.chars().filter(c->c== ch).count();

    }
    // VERSION SIMPLE
//    public static boolean estPalindrome(String texte) {
//
//        return new StringBuilder(texte).reverse().toString().equals(texte);
//    }
    //Version récursive:
    public static boolean estPalindrome(String chaine) {
        if (chaine.length() <= 1) {
            return true;
        }
        if (chaine.charAt(0) != chaine.charAt(chaine.length() - 1)) {
            return false;
        }
        return estPalindrome(chaine.substring(1, chaine.length() - 1));
    }
    /**
     * Exercice 9: Remplace toutes les voyelles par '*'
     * Exemple: remplacerVoyelles("Bonjour") → "B*nj**r"
     */

    public static String remplacerVoyelle(String chaine) {

        return chaine.replaceAll("[aeiouyAEIOUY]","*");
    }
    /**
     * Avec une boucle for:
     */
    public static String remplacerVoyelles(String chaine) {
        String resultat = "";
        String voyelles = "aeiouAEIOU";

        for (int i = 0; i < chaine.length(); i++) {
            char c = chaine.charAt(i);
            if (voyelles.indexOf(c) != -1) {
                resultat += '*';
            } else {
                resultat += c;
            }
        }
        return resultat;


    }
    /*
        Avec StringBuilder (plus performant):
        */
    public static String remplacerVoyelles0(String chaine) {
        StringBuilder sb = new StringBuilder();
        String voyelles = "aeiouAEIOU";

        for (char c : chaine.toCharArray()) {
            if (voyelles.indexOf(c) != -1) {
                sb.append('*');
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    //Et pour remplacer les mots merde,  enculé, imbécile, batard
    /**
     * Exercice 9b: Remplace les mots inappropriés par des astérisques
     * Exemple: censurerMots("Tu es un imbécile") → "Tu es un ********"
     */
    public class Exercice9b {

        public static String censurerMots(String chaine) {
            String[] motsInterdits = {"merde", "enculé", "imbécile", "batard"};
            String resultat = chaine;

            for (String mot : motsInterdits) {
                // Remplace le mot par des astérisques (même nombre que de lettres)
                String censure = "*".repeat(mot.length());
                // (?i) rend la recherche insensible à la casse
                resultat = resultat.replaceAll("(?i)" + mot, censure);
            }

            return resultat;
        }

        // Tests
        public static void main(String[] args) {
            System.out.println(censurerMots("Tu es un imbécile"));              // "Tu es un ********"
            System.out.println(censurerMots("Merde alors"));                    // "***** alors"
            System.out.println(censurerMots("Quel batard"));                    // "Quel ******"
            System.out.println(censurerMots("MERDE et imbécile"));              // "***** et ********"
            System.out.println(censurerMots("Bonjour tout le monde"));          // "Bonjour tout le monde"
        }
    }
//    public static String extraireInitiales(String nomComplet) {
//        String mots [] = nomComplet.split(" ");
//        String initiales = "";
//
//        for( String mot: mots){
//
//            if(!mot.isEmpty()){
//                initiales += mot.charAt(0);
//            }
//
//        }
//        return initiales.toUpperCase();
//    }

    //Avec les Streams (Java 8+):
    public static String extraireInitiales(String nomComplet) {
        return Arrays.stream(nomComplet.split(" "))
                .filter(mot -> !mot.isEmpty())
                .map(mot -> String.valueOf(mot.charAt(0)))
                .collect(Collectors.joining())
                .toUpperCase();
    }
    //Avec expression régulière (approche avancée):

//    public static String extraireInitiales(String nomComplet) {
//        String[] mots = nomComplet.split("\\s+");  // \\s+ gère plusieurs espaces
//        StringBuilder initiales = new StringBuilder();
//
//        for (String mot : mots) {
//            if (!mot.isEmpty()) {
//                initiales.append(mot.charAt(0));
//            }
//        }
//
//        return initiales.toString().toUpperCase();
//    }
   // Version qui gère aussi les tirets:
//public static String extraireInitiales(String nomComplet) {
//    String[] mots = nomComplet.split("[\\s-]+");  // Sépare sur espaces et tirets
//    StringBuilder initiales = new StringBuilder();
//
//    for (String mot : mots) {
//        if (!mot.isEmpty()) {
//            initiales.append(mot.charAt(0));
//        }
//    }
//
//    return initiales.toString().toUpperCase();
//}
// Exemple: "Jean-Pierre Martin" → "JPM"

    /**
     * Exercice 11: Compte le nombre de mots dans une phrase
     * Exemple: compterMots("Java est un langage") → 4
     */
    public class Exercice11 {

        public static int compterMots(String phrase) {
            if (phrase == null || phrase.trim().isEmpty()) {
                return 0;
            }

            String[] mots = phrase.trim().split("\\s+");
            return mots.length;
        }

        // Tests
        public static void main(String[] args) {
            System.out.println(compterMots("Java est un langage"));        // 4
            System.out.println(compterMots("Bonjour le monde"));           // 3
            System.out.println(compterMots("Hello"));                      // 1
            System.out.println(compterMots(""));                           // 0
            System.out.println(compterMots("   "));                        // 0
            System.out.println(compterMots("Un  deux   trois"));           // 3 (gère espaces multiples)
            System.out.println(compterMots("  Bonjour tout le monde  ")); // 4 (gère espaces début/fin)
        }
    }

// Avec les Streams (Java 8+):
//    public static int comptermots(String chaine) {
//
//        return (int)(Arrays.stream(chaine.trim().split(" ")).count());
//    }
    //ou
    public static int compterMots(String phrase) {
        if (phrase == null || phrase.trim().isEmpty()) {
            return 0;
        }

        return (int) Arrays.stream(phrase.trim().split("\\s+"))
                .filter(mot -> !mot.isEmpty())
                .count();
    }

    public static String supprimerEspaces(String texte) {

        return texte.toLowerCase().replace(" ", "");
    }
}