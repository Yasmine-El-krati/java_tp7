package tp7;

public class Main {
	public static void main(String[] args) {
    ShopExpress shop = new ShopExpress();
    double solde = 500.0;

    // --- Partie 1 ---
    System.out.println("=== Partie 1 : Paiement ===");
    try {
        double nouveau = shop.effectuerPaiement(150.0, solde);
        System.out.println("Paiement OK. Nouveau solde : " + nouveau);
        shop.effectuerPaiement(-50.0, solde);
    } catch (IllegalArgumentException e) {
        System.out.println("[ERREUR METIER] " + e.getMessage());
    } catch (ArithmeticException e) {
        System.out.println("[ERREUR METIER] " + e.getMessage());
    } finally {
        System.out.println("Fin de la transaction.");
    }

    // --- Partie 2 ---
    System.out.println("\n=== Partie 2 : Lecture de montant ===");
    System.out.println("Montant : " + shop.lireMontant("300.5"));
    System.out.println("Montant : " + shop.lireMontant("abc"));

    // --- Partie 3 ---
    System.out.println("\n=== Partie 3 : Propagation ===");
    try {
        System.out.println("Montant : " + shop.lireMontantPropage("abc"));
    } catch (NumberFormatException e) {
        System.out.println("[MAIN] Format invalide : " + e.getMessage());
    } catch (IllegalArgumentException e) {
        System.out.println("[MAIN] Valeur invalide : " + e.getMessage());
    }

    // --- Partie 4 ---
    System.out.println("\n=== Partie 4 : Transactions ===");
    double[] transactions = {100.0, 250.0, 75.5};

    try {
        System.out.println("Transaction[1] : " + shop.lireTransaction(transactions, 1));
    } catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("[ERREUR] Indice invalide.");
    } catch (NullPointerException e) {
        System.out.println("[ERREUR] Tableau null.");
    }

    try {
        System.out.println("Transaction[10] : " + shop.lireTransaction(transactions, 10));
    } catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("[ERREUR] Indice 10 hors du tableau (taille=3).");
    } catch (NullPointerException e) {
        System.out.println("[ERREUR] Tableau null.");
    }

    try {
        System.out.println("Transaction : " + shop.lireTransaction(null, 0));
    } catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("[ERREUR] Indice invalide.");
    } catch (NullPointerException e) {
        System.out.println("[ERREUR] Tableau non initialise (null).");
    }
}
}