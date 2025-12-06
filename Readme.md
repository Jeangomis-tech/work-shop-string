/**
* EXERCICES JAVA - MANIPULATION DES STRINGS
* Complète les méthodes ci-dessous
  */

public class ExercicesString {

    // ============ NIVEAU DÉBUTANT ============
    
    /**
     * Exercice 1: Retourne la longueur d'une chaîne
     * Exemple: longueurChaine("Bonjour") → 7
     */
    public static int longueurChaine(String texte) {
        // TON CODE ICI
        return 0;
    }
    
    /**
     * Exercice 2: Transforme une chaîne en majuscules
     * Exemple: enMajuscules("bonjour") → "BONJOUR"
     */
    public static String enMajuscules(String texte) {
        // TON CODE ICI
        return "";
    }
    
    /**
     * Exercice 3: Vérifie si une chaîne contient un mot spécifique
     * Exemple: contientMot("Java est génial", "Java") → true
     */
    public static boolean contientMot(String texte, String mot) {
        // TON CODE ICI
        return false;
    }
    
    /**
     * Exercice 4: Concatène deux chaînes avec un espace entre elles
     * Exemple: concatener("Hello", "World") → "Hello World"
     */
    public static String concatener(String str1, String str2) {
        // TON CODE ICI
        return "";
    }
    
    /**
     * Exercice 5: Retourne le premier caractère d'une chaîne
     * Exemple: premierCaractere("Java") → 'J'
     */
    public static char premierCaractere(String texte) {
        // TON CODE ICI
        return '\0';
    }
    
    // ============ NIVEAU INTERMÉDIAIRE ============
    
    /**
     * Exercice 6: Inverse une chaîne de caractères
     * Exemple: inverser("Bonjour") → "ruojnoB"
     */
    public static String inverser(String texte) {
        // TON CODE ICI
        return "";
    }
    
    /**
     * Exercice 7: Compte le nombre d'occurrences d'un caractère
     * Exemple: compterCaractere("Mississippi", 's') → 4
     */
    public static int compterCaractere(String texte, char caractere) {
        // TON CODE ICI
        return 0;
    }
    
    /**
     * Exercice 8: Vérifie si une chaîne est un palindrome
     * Exemple: estPalindrome("radar") → true
     */
    public static boolean estPalindrome(String texte) {
        // TON CODE ICI
        return false;
    }
    
    /**
     * Exercice 9: Remplace toutes les voyelles par '*'
     * Exemple: remplacerVoyelles("Bonjour") → "B*nj**r"
     */
    public static String remplacerVoyelles(String texte) {
        // TON CODE ICI
        return "";
    }
    
    /**
     * Exercice 10: Extrait les initiales d'un nom complet
     * Exemple: extraireInitiales("Jean Paul Sartre") → "JPS"
     */
    public static String extraireInitiales(String nomComplet) {
        // TON CODE ICI
        return "";
    }
    
    /**
     * Exercice 11: Compte le nombre de mots dans une phrase
     * Exemple: compterMots("Java est un langage") → 4
     */
    public static int compterMots(String phrase) {
        // TON CODE ICI
        return 0;
    }
    
    /**
     * Exercice 12: Supprime les espaces d'une chaîne
     * Exemple: supprimerEspaces("a b c d") → "abcd"
     */
    public static String supprimerEspaces(String texte) {
        // TON CODE ICI
        return "";
    }
    
    // ============ TESTS ============
    
    public static void main(String[] args) {
        System.out.println("=== TESTS DES EXERCICES ===\n");
        
        // Tests Exercice 1
        System.out.println("Exercice 1:");
        System.out.println(longueurChaine("Bonjour") == 7 ? "✓" : "✗");
        
        // Tests Exercice 2
        System.out.println("\nExercice 2:");
        System.out.println(enMajuscules("bonjour").equals("BONJOUR") ? "✓" : "✗");
        
        // Tests Exercice 3
        System.out.println("\nExercice 3:");
        System.out.println(contientMot("Java est génial", "Java") ? "✓" : "✗");
        
        // Tests Exercice 4
        System.out.println("\nExercice 4:");
        System.out.println(concatener("Hello", "World").equals("Hello World") ? "✓" : "✗");
        
        // Tests Exercice 5
        System.out.println("\nExercice 5:");
        System.out.println(premierCaractere("Java") == 'J' ? "✓" : "✗");
        
        // Tests Exercice 6
        System.out.println("\nExercice 6:");
        System.out.println(inverser("Bonjour").equals("ruojnoB") ? "✓" : "✗");
        
        // Tests Exercice 7
        System.out.println("\nExercice 7:");
        System.out.println(compterCaractere("Mississippi", 's') == 4 ? "✓" : "✗");
        
        // Tests Exercice 8
        System.out.println("\nExercice 8:");
        System.out.println(estPalindrome("radar") ? "✓" : "✗");
        
        // Tests Exercice 9
        System.out.println("\nExercice 9:");
        System.out.println(remplacerVoyelles("Bonjour").equals("B*nj**r") ? "✓" : "✗");
        
        // Tests Exercice 10
        System.out.println("\nExercice 10:");
        System.out.println(extraireInitiales("Jean Paul Sartre").equals("JPS") ? "✓" : "✗");
        
        // Tests Exercice 11
        System.out.println("\nExercice 11:");
        System.out.println(compterMots("Java est un langage") == 4 ? "✓" : "✗");
        
        // Tests Exercice 12
        System.out.println("\nExercice 12:");
        System.out.println(supprimerEspaces("a b c d").equals("abcd") ? "✓" : "✗");
    }
}